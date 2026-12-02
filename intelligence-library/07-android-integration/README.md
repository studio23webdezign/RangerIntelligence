# Android transport integration

The Android application will provide separate transport implementations behind a common adapter interface.

## USB host
Research Android USB host mode, device enumeration, vendor/product IDs, user permission flow, interfaces, endpoints, bulk/interrupt transfers, detach handling, power constraints and serial bridge chipset support. Android USB host mode must be supported by the phone and adapter.

## Bluetooth
Treat Bluetooth Classic (often serial-profile adapters) and Bluetooth Low Energy (GATT-based adapters) as different transports. Record discovery, pairing, runtime permissions by Android API level, service/characteristic UUIDs, MTU, reconnect behaviour and security.

## Software boundary
Transport layer moves bytes. Adapter protocol layer translates adapter-specific commands. Vehicle protocol layer implements CAN/ISO-TP/diagnostic services. Vehicle knowledge layer applies verified Ford definitions. UI must expose connection identity and evidence status.

Do not mix adapter AT/ST commands with vehicle diagnostic services.
