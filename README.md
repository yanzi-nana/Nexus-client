# NEXUS Client

Android-native foundation for the NEXUS application.

## Current baseline

- Android application module using Kotlin and Jetpack Compose.
- Minimum Android version: Android 10 (API 29).
- Dark blue visual system with a glass-inspired dashboard.
- Modular feature registry for app-level features.
- Initial screens: Home, Modules, and Settings.

## Architecture direction

The application is organized around a small app shell and independent feature modules. Each module should have a clear responsibility, explicit availability state, and no hidden side effects.

Planned app-level modules include:

- Performance Monitor: display metrics that Android makes available to this app.
- HUD Designer: configure NEXUS-owned interface elements.
- Theme Engine: customize the app appearance.
- Profile Manager: save and restore app preferences.
- Crash Diagnostics: inspect diagnostic reports produced by NEXUS.

## Safety and platform boundaries

This repository is for the Android application and supported integrations. It does not implement process injection, memory editing, protection bypasses, or modifications to third-party game processes. Future game-related integration must use documented and authorized interfaces.

## Build

Open the project in Android Studio with JDK 17 and Android SDK 35 installed, then sync Gradle and run the app configuration.

The Gradle wrapper is not included in this initial commit; Android Studio can generate or configure it for the local environment.

## Version

0.1.0 — initial foundation.
