# Meal Planner Compose UI

Figma `Meal Planner App UI Kit` 기반으로 Jetpack Compose UI를 재구성한 Android 앱입니다.

## Run

```bash
./gradlew :app:assembleDebug
```

APK:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Validate

```bash
./gradlew :app:lintDebug :app:testDebugUnitTest :app:assembleDebug
```

## Screen Flow

`Onboarding -> Login -> StepOne -> StepTwo -> Home`

Home 이후 진입 가능:

- `Milestone`
- `Chat`
- `Settings`
- `Feedback`
- `Notifications`
- `Recipe`
- `Preparation`
- `Upgrade`
