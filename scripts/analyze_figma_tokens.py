#!/usr/bin/env python3
"""
Analyze a Figma file and extract UI tokens for colors, typography, radius, and spacing.

Usage:
  FIGMA_ACCESS_TOKEN=... python3 scripts/analyze_figma_tokens.py --file-key <FIGMA_FILE_KEY>
"""

from __future__ import annotations

import argparse
import json
import os
import statistics
import urllib.error
import urllib.request
from collections import Counter, defaultdict
from dataclasses import dataclass
from typing import Any, Iterable


@dataclass(frozen=True)
class ScreenBox:
    name: str
    left: float
    top: float
    right: float
    bottom: float
    width: float
    height: float


def parse_args() -> argparse.Namespace:
    parser = argparse.ArgumentParser()
    parser.add_argument("--file-key", required=True, help="Figma file key")
    parser.add_argument(
        "--token",
        default=os.getenv("FIGMA_ACCESS_TOKEN", ""),
        help="Figma personal access token (or FIGMA_ACCESS_TOKEN env var)",
    )
    parser.add_argument("--target-width", type=float, default=390.0)
    return parser.parse_args()


def fetch_file_json(file_key: str, token: str) -> dict[str, Any]:
    if not token:
        raise RuntimeError("Missing token. Provide --token or FIGMA_ACCESS_TOKEN env var.")

    request = urllib.request.Request(
        f"https://api.figma.com/v1/files/{file_key}",
        headers={"X-Figma-Token": token},
    )
    try:
        with urllib.request.urlopen(request, timeout=30) as response:
            return json.load(response)
    except urllib.error.HTTPError as err:
        raise RuntimeError(f"Figma API error: HTTP {err.code}") from err


def iter_nodes(node: dict[str, Any], path: str = "") -> Iterable[tuple[dict[str, Any], str]]:
    current_path = f"{path}/{node.get('name', '')}"
    yield node, current_path
    for child in node.get("children") or []:
        yield from iter_nodes(child, current_path)


def to_hex(color: dict[str, float], opacity: float = 1.0) -> str:
    r = round(color.get("r", 0.0) * 255)
    g = round(color.get("g", 0.0) * 255)
    b = round(color.get("b", 0.0) * 255)
    if abs(opacity - 1.0) < 1e-6:
        return f"#{r:02X}{g:02X}{b:02X}"
    a = round(opacity * 255)
    return f"#{r:02X}{g:02X}{b:02X}{a:02X}"


def get_solid_fills(node: dict[str, Any]) -> list[str]:
    result: list[str] = []
    for fill in node.get("fills") or []:
        if not isinstance(fill, dict):
            continue
        if fill.get("visible", True) is False:
            continue
        if fill.get("type") != "SOLID" or not fill.get("color"):
            continue
        result.append(to_hex(fill["color"], float(fill.get("opacity", 1.0))))
    return result


def get_box(node: dict[str, Any]) -> tuple[float, float, float, float] | None:
    box = node.get("absoluteBoundingBox") or {}
    x = box.get("x")
    y = box.get("y")
    w = box.get("width")
    h = box.get("height")
    if any(v is None for v in (x, y, w, h)):
        return None
    return float(x), float(y), float(w), float(h)


def get_uniform_radius(node: dict[str, Any]) -> float | None:
    if isinstance(node.get("cornerRadius"), (int, float)):
        return float(node["cornerRadius"])

    radii = node.get("rectangleCornerRadii")
    if isinstance(radii, list) and radii and all(isinstance(v, (int, float)) for v in radii):
        first = float(radii[0])
        if all(abs(float(v) - first) < 1e-3 for v in radii):
            return first
    return None


def find_mockups_canvas(root: dict[str, Any]) -> dict[str, Any]:
    for child in root.get("children") or []:
        if child.get("name") == "Mockups":
            return child
    raise RuntimeError("Could not find 'Mockups' canvas in this file.")


def build_screen_boxes(mockups: dict[str, Any]) -> list[ScreenBox]:
    boxes: list[ScreenBox] = []
    for child in mockups.get("children") or []:
        if child.get("type") != "FRAME":
            continue
        box = get_box(child)
        if not box:
            continue
        x, y, w, h = box
        if w >= 219 and h >= 470:
            boxes.append(ScreenBox(child.get("name", ""), x, y, x + w, y + h, w, h))
    if not boxes:
        raise RuntimeError("No screen-sized FRAMEs found in Mockups.")
    return boxes


def containing_screen(node: dict[str, Any], screens: list[ScreenBox]) -> ScreenBox | None:
    box = get_box(node)
    if not box:
        return None
    x, y, w, h = box
    cx = x + (w / 2)
    cy = y + (h / 2)
    for screen in screens:
        if screen.left - 0.5 <= cx <= screen.right + 0.5 and screen.top - 0.5 <= cy <= screen.bottom + 0.5:
            return screen
    return None


def normalize(value: float, scale: float) -> float:
    return round(value * scale, 1)


def main() -> None:
    args = parse_args()
    payload = fetch_file_json(args.file_key, args.token)
    root = payload["document"]
    mockups = find_mockups_canvas(root)
    screens = build_screen_boxes(mockups)
    screen_width = statistics.median([screen.width for screen in screens])
    scale = args.target_width / screen_width

    fill_area = Counter()
    text_color = Counter()
    full_screen_bg = Counter()
    button_accent = Counter()
    text_styles = Counter()
    style_samples: defaultdict[tuple[Any, ...], list[str]] = defaultdict(list)
    button_radii: list[float] = []
    card_radii: list[float] = []
    card_insets: list[float] = []
    cta_insets: list[float] = []

    for node, path in iter_nodes(mockups):
        screen = containing_screen(node, screens)
        if not screen:
            continue

        box = get_box(node)
        fills = get_solid_fills(node)

        if box:
            _, _, width, height = box
            area = max(width * height, 1.0)
        else:
            width = height = 0.0
            area = 1.0

        for color in fills:
            fill_area[color] += area
            if node.get("type") == "TEXT":
                text_color[color] += 1

        if box and width >= screen.width - 1 and height >= screen.height - 1 and fills:
            full_screen_bg[fills[0]] += 1

        if "button" in path.lower():
            radius = get_uniform_radius(node)
            if radius and 0 < radius <= 20:
                button_radii.append(radius)
            for color in fills:
                if color not in {"#FFFFFF", "#000000", "#060606"}:
                    button_accent[color] += area

        if node.get("type") == "TEXT":
            style = node.get("style") or {}
            size = style.get("fontSize")
            family = style.get("fontFamily")
            weight = style.get("fontWeight")
            line_height = style.get("lineHeightPx")
            if isinstance(size, (int, float)):
                key = (
                    family,
                    int(weight) if isinstance(weight, (int, float)) else None,
                    round(float(size), 2),
                    round(float(line_height), 2) if isinstance(line_height, (int, float)) else None,
                )
                text_styles[key] += 1
                if len(style_samples[key]) < 2:
                    text = (node.get("characters") or "").replace("\n", " ")
                    style_samples[key].append(text[:80])

        if node.get("type") == "RECTANGLE" and box:
            x, _, width, height = box
            radius = get_uniform_radius(node)

            is_card_shape = 0.8 * screen.width <= width <= 0.96 * screen.width and 70 <= height <= 140
            if is_card_shape and radius and 0 < radius <= 20:
                card_radii.append(radius)
                left = x - screen.left
                right = screen.right - (x + width)
                if left >= 0 and right >= 0:
                    card_insets.append((left + right) / 2)

            is_cta_shape = 0.75 * screen.width <= width <= 0.95 * screen.width and 24 <= height <= 40
            if is_cta_shape and fills and fills[0] == "#8A47EB":
                left = x - screen.left
                right = screen.right - (x + width)
                if left >= 0 and right >= 0:
                    cta_insets.append((left + right) / 2)

    primary_background = full_screen_bg.most_common(1)[0][0]
    primary_accent = button_accent.most_common(1)[0][0] if button_accent else "#8A47EB"
    primary_text = text_color.most_common(1)[0][0] if text_color else "#000000"

    typography = []
    for (family, weight, size, line_height), count in text_styles.most_common(10):
        typography.append(
            {
                "count": count,
                "family": family,
                "weight": weight,
                "fontSizeRaw": size,
                "fontSizeScaled": round(normalize(size, scale)),
                "lineHeightRaw": line_height,
                "lineHeightScaled": round(normalize(line_height, scale)) if line_height else None,
                "samples": style_samples[(family, weight, size, line_height)],
            }
        )

    result = {
        "fileName": payload.get("name"),
        "scale": {
            "previewWidth": round(screen_width, 2),
            "targetWidth": args.target_width,
            "multiplier": round(scale, 4),
        },
        "colors": {
            "mainBackground": primary_background,
            "pointColor": primary_accent,
            "textPrimary": primary_text,
            "topBackgroundCandidates": full_screen_bg.most_common(5),
            "topFillColorsByArea": fill_area.most_common(10),
            "topTextColors": text_color.most_common(10),
        },
        "shapeAndSpacing": {
            "buttonRadiusRaw": round(statistics.median(button_radii), 2) if button_radii else None,
            "buttonRadiusDp": round(normalize(statistics.median(button_radii), scale)) if button_radii else None,
            "cardRadiusRaw": round(statistics.median(card_radii), 2) if card_radii else None,
            "cardRadiusDp": round(normalize(statistics.median(card_radii), scale)) if card_radii else None,
            "cardInsetRaw": round(statistics.median(card_insets), 2) if card_insets else None,
            "cardInsetDp": round(normalize(statistics.median(card_insets), scale)) if card_insets else None,
            "ctaInsetRaw": round(statistics.median(cta_insets), 2) if cta_insets else None,
            "ctaInsetDp": round(normalize(statistics.median(cta_insets), scale)) if cta_insets else None,
        },
        "typographyTop10": typography,
    }

    print(json.dumps(result, ensure_ascii=False, indent=2))


if __name__ == "__main__":
    main()
