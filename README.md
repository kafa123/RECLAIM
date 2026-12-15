<div align="center">

# RECLAIM

**Take your days back.**

An Android app for habits, routines, and personal progress, where your real life is the game and you're the only player.

![Android](https://img.shields.io/badge/Android-3DDC84?style=flat&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=flat&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-4285F4?style=flat&logo=jetpackcompose&logoColor=white)
![Status](https://img.shields.io/badge/status-work_in_progress-orange?style=flat)

</div>

---

## The idea

Most habit trackers give you a checklist and a streak counter. Miss a day and the streak dies, and so does your motivation.

RECLAIM is my attempt at a different loop. Habits and routines feed a progression system borrowed from RPGs, so showing up slowly builds something instead of just avoiding a broken streak. The point is to feel like you're leveling up, not being graded.

It's a solo project, still early, and the RPG part is the thing I'm most excited to build and haven't built yet.

## Quest log

What's done, and what's still ahead.

- [x] Create, edit, and delete habits
- [x] Local database setup
- [x] Basic progress tracking
- [ ] Habit completion history
- [ ] Routine management
- [ ] Dashboard
- [ ] Analytics
- [ ] RPG progression system (the main event)

<!--
Add screenshots here once the UI settles, e.g.
<img src="docs/home.png" width="240" />
-->

## Under the hood

| Piece | What it does here |
|---|---|
| **Kotlin** | The whole app |
| **Jetpack Compose + Material 3** | UI, declarative, no XML layouts |
| **Room** | Local database for habits and progress, everything stays on the device |
| **Coroutines & Flow** | Keeps the UI in sync when the data changes |
| **Navigation Compose** | Moving between screens |
| **MVVM** | UI stays dumb, ViewModels hold the logic, repositories own the data |

## How it's laid out

```
com.example.reclaim/
├── core/
│   └── navigation/      # screen routes and nav graph
├── data/
│   ├── local/
│   │   ├── dao/         # Room queries
│   │   └── entity/      # database tables
│   └── repository/      # the layer the ViewModels talk to
└── ui/                  # screens and composables
```

## Run it yourself

You need [Android Studio](https://developer.android.com/studio) and either a physical Android device or an emulator.

1. Clone the repo
   ```bash
   git clone https://github.com/kafa123/RECLAIM.git
   ```
2. Open the folder in Android Studio and let Gradle finish syncing
3. Pick a device or emulator and hit **Run**

Prefer the terminal? With a device or emulator connected:

```bash
./gradlew installDebug
```

## Status

Work in progress. Things will move, break, and get rewritten as the progression system takes shape.

---

<div align="center">

Built by [Kafa](https://github.com/kafa123)

</div>