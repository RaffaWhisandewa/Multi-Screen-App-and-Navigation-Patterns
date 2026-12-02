# SalatKu - Multi-Screen App and Navigation Patterns (M17)

SalatKu (Kotlin + Jetpack Compose) with Jetpack Navigation Compose added.

- Bottom navigation: Home, Tracker, Tasbih (state in `ShalatkuApp`).
- Tracker tab hosts a nested `NavHost` (`TrackerTabWithDetail.kt`) with type-safe routes
  `Home` and `PrayerDetail(name)` (`Destinations.kt`).
- Tapping a prayer row in the Tracker opens `PrayerDetailScreen`; Back pops the back stack.
- MVVM: `SalatKuViewModel` exposes `SalatKuUiState` via StateFlow.

Stack: AGP 9.1.1, Kotlin 2.2.10, Compose BOM 2024.09.00, Navigation Compose 2.9.8,
kotlinx-serialization-json 1.9.0, Gradle 9.3.1.
