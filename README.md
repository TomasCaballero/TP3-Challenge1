# Challenge1 - Android App

An Android application built with Kotlin and Jetpack Compose featuring authentication screens and modern UI components.

## Features

- Welcome Screen with modern UI design
- User Login functionality
- User Registration system  
- Reusable UI components (buttons, forms)
- Material Design 3 theming
- Social login integration support

## Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Target SDK**: Android 14 (API 36)
- **Minimum SDK**: Android 8.1 (API 27)
- **Build Tool**: Gradle with Kotlin DSL

## Project Structure

```
app/src/main/java/com/example/challenge1/
├── ui/
│   ├── components/         # Reusable UI components
│   ├── screens/           # App screens (Welcome, Login, Register)
│   └── theme/            # Material Design theme configuration
└── MainActivity.kt       # Main activity
```

## Getting Started

1. Clone the repository
2. Open the project in Android Studio
3. Sync the project with Gradle files
4. Run the app on an emulator or physical device

## Viewing Different Screens

Currently, the app displays the Register screen by default. To view other screens, modify `MainActivity.kt`:

```kotlin
// In MainActivity.kt, uncomment the desired screen and comment others:
//WelcomeScreen(modifier = Modifier.padding(innerPadding))
//LoginScreen(modifier = Modifier.padding(innerPadding))
RegisterScreen(modifier = Modifier.padding(innerPadding))  // Currently active
```

## Build

```bash
./gradlew assembleDebug
```

## Requirements

- Android Studio Arctic Fox or later
- JDK 11 or later
- Android SDK with API 36