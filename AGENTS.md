# Restaurant App - Development Commands

## Prerequisites
- Android SDK installed and ANDROID_HOME environment variable set
- Java 17+ JDK installed
- Android device or emulator running

## Build & Run

```bash
# Build the debug APK
./gradlew assembleDebug

# Install on connected device/emulator
./gradlew installDebug

# Run unit tests
./gradlew test

# Run instrumentation tests (requires connected device)
./gradlew connectedAndroidTest
```

## Test Infrastructure

Unit tests are in `RestaurantApp/app/src/test/java/`:
- `MenuItemTest.kt` - Tests for MenuItem displayPrice formatting
- `ResourceTest.kt` - Tests for Resource sealed class states
- `ReservationViewModelTest.kt` - Tests for ReservationViewModel

## Application Structure

```
RestaurantApp/
├── app/
│   ├── src/main/
│   │   ├── java/com/restaurant/
│   │   │   ├── MainActivity.kt          # App entry point
│   │   │   ├── data/
│   │   │   │   ├── api/                 # Retrofit API service
│   │   │   │   ├── local/               # Room database & SessionManager
│   │   │   │   ├── model/               # Data classes
│   │   │   │   └── repository/          # Repositories
│   │   │   ├── ui/
│   │   │   │   ├── navigation/          # NavGraph, Routes
│   │   │   │   ├── screens/             # Compose screens
│   │   │   │   └── theme/               # Material3 theme
│   │   │   └── viewmodel/               # ViewModels
│   │   └── res/                         # Android resources
│   └── AndroidManifest.xml
├── build.gradle.kts
└── settings.gradle.kts
```

## Fixed Issues

- Added missing `import androidx.compose.ui.unit.dp` to Homepage.kt
- Fixed `Color.White` → `ColorWhite` references in SignUpScreen.kt and SignInScreen.kt
- Created missing AndroidManifest.xml, MainActivity.kt, and resource files