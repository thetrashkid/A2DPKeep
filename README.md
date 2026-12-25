# A2DP Keep

Keep a classic Bluetooth A2DP playback route while using a different microphone in Android voice chat. A2DP Keep is an experimental Android audio-routing app and a derivative of [Split Voice](https://github.com/meatcar/split-voice), with an added manual-profile option for classic Bluetooth A2DP output.

## What it changes

Android normally routes classic Bluetooth headset microphone + speaker audio through HFP/SCO for calls. A2DP Keep lets you try a different combination for app-based voice chat: **phone microphone in, Bluetooth A2DP out**. It sets Android's preferred capture and playback routes through the system audio service; it does not transcode audio or increase the Bluetooth radio's bandwidth.

## Requirements

- Android 16 or 17 (API 36 or 37).
- [Shizuku](https://shizuku.rikka.app/) started with wireless debugging (ADB shell), not root.
- A Bluetooth headset that exposes an A2DP output endpoint, plus the phone's built-in microphone.

A regular third-party app cannot set the system-wide preferred devices used by other apps. The public Android communication-device API only controls routing for the app that calls it. Shizuku is therefore required for this system-wide routing approach; root is not required.

## Configure a classic Bluetooth headset

1. Pair the headset normally over Bluetooth and connect it.
2. Open A2DP Keep, connect to Shizuku and grant its request.
3. Open **Advanced → Profiles** and create a profile.
4. Add **Phone mic** to the Mics list.
5. Add the headset's **Bluetooth A2DP** endpoint to Headphones.
6. Select this profile under **All apps**, or create an app override for Discord.
7. Start a voice chat and check the in-app route status/diagnostics. Confirm that Android reports the A2DP output and phone microphone; if Discord selects SCO itself, its own routing has won.

A2DP is exposed only in manual profiles. The existing **Automatic** and **All recordings** policies are unchanged. Do not select the headset's classic Bluetooth microphone if you are trying to keep A2DP playback: that microphone normally requires HFP/SCO.

## HyperX Cloud III note

There are different products with similar names. The original **Cloud III Wireless** uses a 2.4 GHz USB dongle and has no Bluetooth connection; use its USB-C dongle with the phone (and a suitable USB adapter if needed). **Cloud III S Wireless** supports both 2.4 GHz and Bluetooth 5.3. Its Bluetooth connection lists classic A2DP/HFP and SBC/AAC codecs, not LE Audio/LC3. For that model, either try the phone-mic + A2DP profile or use the 2.4 GHz USB-C dongle for a more reliable bypass of Bluetooth call-mode switching. See [HyperX Cloud III S specifications](https://hyperx.com/products/hyperx-cloud-iii-s-wireless-gaming-headset) and [the original Cloud III Wireless specifications](https://hyperx.com/products/hyperx-cloud-iii-wireless-gaming-headset).

## Limits and safety

- This is a system routing preference, not a guarantee. Android, the headset firmware, or the voice app can refuse or override it.
- Cellular calls (`MODE_IN_CALL`) are not guaranteed; this targets app voice chat while Android is in communication mode.
- If A2DP disappears or the route is rejected, restore routing in the app and use the headset's 2.4 GHz USB dongle or a wired/USB audio path.
- Shizuku started over wireless debugging must be restarted after a reboot.
- The app does not record or transmit your audio. Read [PRIVACY.md](PRIVACY.md).

## Build

The project uses the Gradle wrapper. From a Linux environment with Android SDK 36 installed and JDK 17:

```sh
./gradlew testDebugUnitTest assembleDebug
```

The debug APK is written under `app/build/outputs/apk/debug/`.

## Credits and licence

A2DP Keep is a derivative of [meatcar/Split Voice](https://github.com/meatcar/split-voice). Original copyright notices and the Apache-2.0 licence are retained. See [LICENSE](LICENSE), [NOTICE](NOTICE), and [THIRD_PARTY_NOTICES](THIRD_PARTY_NOTICES).
