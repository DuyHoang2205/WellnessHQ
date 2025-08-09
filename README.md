# WellnessHQ

Jetpack Compose wellness tracker with habits, moods, quotes, and location.

## Tech
- Kotlin, Compose, Navigation
- Room (SQLite), Retrofit (ZenQuotes API)
- Clean Architecture (data/domain/presentation)
- Hilt DI

## Features
- Habit Hustle: add/toggle/delete daily habits, auto-fallback defaults
- Mood-o-Matic: emoji mood logging + notes, daily list
- PepTalk Central: fetch motivational quotes (offline fallback)
- GeoSense: last known location display

## Build
- Android Studio Ladybug+ | Kotlin 1.9
- Min SDK 24, Target 35

## Run
1. Open in Android Studio
2. Sync Gradle, then Run on device/emulator

## Modules
- `data/` DAOs, Entities, Repositories, Retrofit API
- `domain/` Models, Repository interfaces, UseCases
- `presentation/` Compose screens + ViewModels
- `di/` Hilt modules

## Notes
- Hilt entry points: `WellnessHQApplication` (`@HiltAndroidApp`) and `MainActivity` (`@AndroidEntryPoint`)
- Room schema export disabled for simplicity.
