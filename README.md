# Discord Activity Mobile (Android starter)

This is a native Android starter project adapted from the uploaded Discord Fake Game Launcher concept.

## Important limitation
The original project works by creating and launching dummy Windows `.exe` processes so the Discord desktop client detects them. Android cannot run those Windows executables, and Discord does not expose an official Android API for changing a personal account's Game Activity through the Windows Discord RPC mechanism.

This project therefore provides a native Android interface and a local Rich Presence-style preview only. It does **not** publish a fake Game Activity to Discord.

## Build
Open this folder in Android Studio, allow Gradle sync, then choose **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
Requirements: Android Studio with Android SDK 35 and JDK 17 or newer.
