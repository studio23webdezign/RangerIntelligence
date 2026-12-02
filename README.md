# Ranger Intelligence

Native Android vehicle diagnostics and communication platform, initially targeting the Next-Generation Ford Ranger (P703).

**Status:** Android UI foundation and initial communication-engine contracts are in place. The app still uses simulated diagnostics; no physical adapter driver or real-vehicle communication has been validated.

## Product direction
Build and own the Android-side vehicle communication stack, with interchangeable USB and Bluetooth transports, adapter-specific drivers, protocol implementations and traceable vehicle definitions. P703 is the first validation platform; the architecture is intended to expand.

## Initial scope
- Kotlin and Jetpack Compose Android application.
- Research coverage for P703 market, model-year and engine variants; applicability must be verified per vehicle/VIN.
- Simulated adapter connection, scan, example DTCs and live-data preview.
- Offline-first architecture.
- USB and Bluetooth transport paths have equal priority.
- Separate technical intelligence library with evidence labels and source traceability.

## Current engineering foundation
- `transport/ByteTransport.kt`: physical phone-to-interface byte-stream contract.
- `can/CanFrame.kt` and `can/CanFrameChannel.kt`: Classical CAN frame model and raw-frame adapter boundary.
- `protocol/isotp/IsoTpMessageReassembler.kt`: initial inbound ISO-TP Classical CAN reassembly (SingleFrame, FirstFrame and ConsecutiveFrame sequence checking).
- `docs/architecture/communication-engine.md`: layer boundaries, scope and safety rules.

These are software contracts/codecs only. There is no USB serial driver, Bluetooth adapter driver, CAN interface implementation, Flow Control sender, UDS service client or vehicle-tested connection yet. A command-mode ELM327 must not be treated as a raw CAN frame interface.

## Run
1. Clone the repository and open its root in Android Studio.
2. Use a recent Android Studio / Android Gradle Plugin 8.9-compatible setup.
3. Sync Gradle and run the `app` configuration on an Android 8.0 (API 26)+ emulator or device.

The Gradle wrapper is not included yet. Android Studio can use its configured Gradle installation, or generate a wrapper locally using `gradle wrapper`.

## Safety and accuracy
- Simulator screens are labelled DEMO.
- Initial physical-vehicle work is read-only and limited to documented, validated requests.
- No ECU write, coding, adaptation, programming, security access or code clearing is implemented.
- Generic OBD-II does not expose every vehicle module. Real P703 coverage requires compatible hardware, verified protocol definitions and tests on each vehicle configuration.
- Never use simulated readings for repair or road-safety decisions.

## Architecture
`transport/` physical byte streams · `can/` CAN frame abstraction · `protocol/` transport protocols · `domain/` vehicle and diagnostic models · `data/` repositories · `ui/` Compose screens and theme.

## Roadmap
1. Complete and test protocol codecs and transport contracts.
2. Implement USB and Bluetooth adapter drivers with explicit capability reporting.
3. Add read-only OBD-II and validate against a real adapter.
4. Add documented CAN/ISO-TP/UDS read-only support through a suitable raw-CAN interface.
5. Expand P703 module and data definitions only when supported by traceable sources and repeatable tests.

## Technical intelligence library
The research knowledge base is maintained separately from the Android app in [`intelligence-library/`](intelligence-library/README.md). It covers P703 vehicle and engine applicability, workshop-document indexing, diagnostic protocols, USB/Bluetooth adapters, Android transport integration, structured diagnostic data and validation. Every claim carries an evidence status; the library is research scaffolding, not proof of real-vehicle compatibility.
