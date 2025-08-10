Student ID: s3927196
Student Name: Hoang Nguyen Bao Duy

App: WellnessHQ — Personal Wellness Tracker

Functionality:
1. LaunchPad splash and main hub navigation (AppNavGraph with routes: Geo, Hub, Hustle, LaunchPad, Pep, Vibe).
2. HabitHustle: add/list/toggle/delete daily habits stored in Room.
3. MoodOMatic: emoji-based mood logging with optional note; displays a blended color circle for the day; shows today's log.
4. PepTalk Central: fetches random quotes from ZenQuotes via Retrofit, persists to Room, and displays them; manual refresh with loading/error state.
5. GeoSense: requests location permissions and shows current location using FusedLocationProviderClient (Play Services).
6. Dependency Injection with Hilt (@HiltAndroidApp application and modules for DB, network, repositories, use cases).
7. Architecture: MVVM with domain use-cases, repository interfaces, and data layer implementations.
8. Compose UI with Material 3 components and Navigation Compose.

Technology Used:
- Kotlin 2.0.20
- Android Gradle Plugin 8.6.1
- Jetpack Compose (BOM 2024.12.01) + Material3
- Navigation Compose 2.8.3
- Hilt 2.52
- Room 2.6.1
- Retrofit 2.11.0 + OkHttp 4.12.0
- kotlinx-serialization 1.6.3
- Google Play services Location 21.3.0
- Core SplashScreen 1.0.1

Unimplemented / Incomplete Technical Requirements:
1. Unit/UI tests are not implemented beyond template Example tests.
2. Mood visualization uses a simple blended color circle (no Canvas-based custom drawing).
3. No offline-first caching strategy beyond storing the latest fetched quotes; no background sync/notifications.
4. Top bar is defined per-screen; there is no shared reusable TopBar component.

Permissions declared: android.permission.ACCESS_COARSE_LOCATION, android.permission.INTERNET, android.permission.ACCESS_FINE_LOCATION, android.permission.ACCESS_FINE_LOCATION, android.permission.ACCESS_NETWORK_STATE, com.example.wellnesshq.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION