# Anchor

A native Android application for tracking portfolio holdings, built with Kotlin and Jetpack Compose. The application uses Room Database for persistent, on-device data storage.

## Overview

The app provides an interface for keeping track of portfolio holdings. Data is stored locally using Room, allowing it to remain available between application sessions.

The user interface is built with Jetpack Compose and Material 3, with Navigation Compose handling in-app navigation.

## Features

- Portfolio and holdings tracking
- Persistent local storage using Room Database
- Native Android interface built with Jetpack Compose
- Material 3 UI components and theming
- In-app navigation using Navigation Compose

## Tech Stack

- **Kotlin** – Primary programming language
- **Jetpack Compose** – Declarative UI toolkit for Android
- **Material 3** – UI components and theming
- **Navigation Compose** – Navigation between app screens
- **Room** – Local database persistence
- **KSP (Kotlin Symbol Processing)** – Compile-time processing for Room database code generation

## Application Architecture

The application uses a native Android architecture with a Compose-based UI and a local persistence layer.

- **UI:** Jetpack Compose and Material 3
- **Navigation:** Navigation Compose
- **Persistence:** Room Database with Room KTX
- **Code generation:** KSP with the Room compiler

Room provides the local persistence layer, while Jetpack Compose is responsible for displaying the application interface.

## Local Data Storage

The app uses [Room](https://developer.android.com/training/data-storage/room), an abstraction layer over SQLite, for on-device data storage.

Room Runtime, Room KTX, and the Room compiler are included in the Android build configuration, with KSP handling compile-time code generation. This provides local database storage without requiring a separately hosted database for the configured storage workflow.

## Getting Started

### Prerequisites

- Android Studio
- Android SDK 37
- An Android emulator or physical Android device

### 1. Clone the repository

```bash
git clone https://github.com/Shaahmir/Anchor.git
cd Anchor
```

### 2. Open the application

Open the repository in Android Studio and allow Gradle to sync. Ensure the Android SDK required by the application is installed.

### 3. Run the application

Select an Android emulator or connected device, then run the `app` configuration from Android Studio.

You can also build the debug APK from the command line.

**Windows:**

```powershell
.\gradlew.bat assembleDebug
```

**macOS / Linux:**

```bash
./gradlew assembleDebug
```

The generated debug APK is located at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## **Development Scope**

The application covers the following Android development concepts and technologies:

- Kotlin for Android development
- Jetpack Compose UI development
- Room Database integration
- SQLite-based local persistent storage
- Database entities, DAOs, and CRUD operations
- Portfolio and holdings management
- Storing and retrieving portfolio data locally
- Material 3 UI components and theming

The application continues to evolve with improvements to portfolio management, data persistence, and user experience.

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.