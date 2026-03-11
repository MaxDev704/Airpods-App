# AirPods Control Center Android

Premium Android app (Kotlin + Jetpack Compose) for controlling AirPods listening modes with an Apple-inspired dark glass interface.

## Implemented Features
- Bluetooth detection pipeline (`BluetoothManager`, `AirPodsDetector`) for connected device discovery and AirPods model filtering.
- Battery module (`BatteryManager`) for left/right/case battery presentation.
- Noise controls (`NoiseControlManager`) supporting:
  - Noise Cancellation
  - Transparency
  - Off
  - Adaptive
- Quick toggle button for instant **Noise Cancellation ↔ Transparency** switching.
- Home screen widget scaffold (`NoiseWidget`) for quick actions.
- Compose UI screens:
  - Main status card
  - Noise control panel
  - Battery indicators

## Project Structure
```text
AirPodsControlCenter/
  MainActivity.kt
  App.kt
  bluetooth/
    BluetoothManager.kt
    AirPodsDetector.kt
  airpods/
    NoiseControlManager.kt
    BatteryManager.kt
  ui/
    MainScreen.kt
    NoiseControlPanel.kt
    BatteryView.kt
  widgets/
    NoiseWidget.kt
```

## Open and Run in Android Studio
1. Open Android Studio Iguana or newer.
2. Select **Open** and choose this repository root (`Airpods-App`).
3. Let Gradle sync complete.
4. Connect an Android 10+ device (or start emulator).
5. Build and run the `app` configuration.

## Testing with AirPods Pro 2
1. Pair AirPods Pro 2 in Android Bluetooth settings.
2. Ensure Bluetooth permissions are granted.
3. Open the app and verify the connected AirPods name appears.
4. Tap listening mode chips and observe current mode updates.
5. Tap **Quick Toggle** to switch between Noise Cancellation and Transparency instantly.
6. Verify battery card updates when device is connected.
7. Add the home-screen widget and confirm quick control UI appears.

## Notes
- Some advanced AirPods controls depend on vendor-specific BLE metadata and command channels not publicly standardized on Android.
- Current architecture already isolates those extension points in managers for future production integration.
