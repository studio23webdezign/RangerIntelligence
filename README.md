# Ranger Intelligence

Native Android diagnostic software for the Next-Generation Ford Ranger (P703).

**Status:** Foundation with simulated diagnostics only. No real vehicle communication is implemented. All scan results and sensor readings are demo data, not measurements from a vehicle.

## Initial scope
- Kotlin and Jetpack Compose Android application.
- P703 profiles for 2.0L single-turbo diesel, 2.0L bi-turbo diesel, 3.0L V6 turbodiesel and supported petrol configurations.
- Simulated adapter connection, scan, example DTCs and live-data preview.
- Offline-first architecture, prepared for Room persistence and USB/Bluetooth transports.

## Run
1. Clone the repository and open its root in Android Studio.
2. Use a recent Android Studio / Android Gradle Plugin 8.9-compatible setup.
3. Sync Gradle and run the `app` configuration on an Android 8.0 (API 26)+ emulator or device.

The Gradle wrapper is not included in this initial commit. Android Studio can use its configured Gradle installation, or generate a wrapper locally using `gradle wrapper`.

## Safety and accuracy
- Simulator screens are labelled DEMO.
- No ECU write, coding, adaptation, programming, security access or code clearing is implemented.
- Generic OBD-II does not expose every vehicle module. Real P703 coverage requires compatible hardware, verified protocol definitions and tests on each vehicle configuration.
- Never use simulated readings for repair or road-safety decisions.

## Architecture
`domain/` vehicle and diagnostic models · `data/` demo repository · `ui/` Compose screens and theme.

## Roadmap
USB OTG/Bluetooth transport abstractions → validated read-only OBD-II → verified Ford-specific definitions → expanded module coverage.

## Technical intelligence library

The research knowledge base is maintained separately from the Android app in [`intelligence-library/`](intelligence-library/README.md). It covers P703 vehicle and engine applicability, workshop-document indexing, diagnostic protocols, USB/Bluetooth adapters, Android transport integration, structured diagnostic data and validation. Every claim carries an evidence status; the initial library is research scaffolding, not proof of real-vehicle compatibility.
