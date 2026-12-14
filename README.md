# RECLAIM

RECLAIM is a personal development app for Android, built with Kotlin and Jetpack Compose.

The goal is to build a space for managing habits, routines, and personal progress, with a progression system inspired by RPG games.

The project is currently a work in progress.

## Tech Stack

- Kotlin
- Jetpack Compose
- Material 3
- Room Database
- Kotlin Coroutines & Flow
- Navigation Compose
- MVVM

## Current Progress

- [x] Habit creation, editing, and deletion
- [x] Local database setup
- [x] Basic progress tracking
- [ ] Habit completion history
- [ ] Routine management
- [ ] Dashboard
- [ ] Analytics
- [ ] RPG progression system

## Project Structure

```text
com.example.reclaim/
├── core/
│   └── navigation/
├── data/
│   ├── local/
│   │   ├── dao/
│   │   └── entity/
│   └── repository/
└── ui/
```

## Development

Open the project in Android Studio, let Gradle sync, then run it on an Android device or emulator.

More features and improvements will be added as development continues.