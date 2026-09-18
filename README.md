# Android Google Maps API Example

**Android Google Maps API integration coursework example.**

![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Google Maps](https://img.shields.io/badge/Google_Maps-4285F4?style=for-the-badge&logo=googlemaps&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&logo=gradle&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Archived-gray?style=for-the-badge)

---

## Overview

A native Android example project demonstrating Google Maps integration. The app structure includes map configuration, location-oriented screens, and basic activity navigation around map-based content.

## Project Status

Completed coursework project, archived as part of my portfolio. Not actively maintained.

## Features

- Integrates Google Maps into a native Android project
- Defines map-related activity and manifest configuration
- Separates screens for location and place-oriented flows
- Demonstrates the setup required for map API usage on Android

## Tech Stack

| Layer | Technology |
|---|---|
| Platform | Android |
| Language | Kotlin / Java project structure |
| Maps | Google Maps API |
| Build | Gradle |

## Getting Started

### API Key Setup

The original API key was removed before publishing. To run the map screen:

1. Create a Google Maps API key from Google Cloud Console.
2. Replace `YOUR_GOOGLE_MAPS_API_KEY` in `app/src/main/AndroidManifest.xml`.
3. Restrict the key to your package name and SHA certificate fingerprint.

### Run

1. Open the project in Android Studio.
2. Add your Google Maps API key.
3. Sync Gradle.
4. Run the app on an emulator or Android device.

## Project Structure

```
android-google-maps-api-example/
├── app/
│   ├── src/
├── gradle/wrapper/
├── LICENSE
├── README.md
├── build.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
├── settings.gradle.kts
```

No private API key, `local.properties`, APK, or generated build output is committed.

## License

[MIT License](./LICENSE)
