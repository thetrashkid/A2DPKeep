# A2DP Keep

**Bluetooth-only audio routing for the HyperX Cloud III S Wireless and other classic Bluetooth headsets.** Keep the headset connected over Bluetooth, use the phone microphone for voice chat, and ask Android to keep the headset's A2DP playback endpoint instead of switching the output to HFP/SCO. The phone's USB-C port stays free for charging; this app does not require the USB wireless dongle.

A2DP Keep is an experimental Android routing app and a derivative of [meatcar/Split Voice](https://github.com/meatcar/split-voice), with a manual-profile option for classic Bluetooth A2DP output.

## Why this is needed

The HyperX Cloud III S Wireless supports Bluetooth 5.3 with classic A2DP and HFP profiles. HyperX lists SBC, MPEG-2 and AAC-LC Bluetooth codecs; it does not list LE Audio/LC3. A2DP is the normal media playback path. HFP/SCO is the classic bidirectional headset-call path, which is usually lower fidelity.

A2DP Keep tries a different combination for app-based voice chat: **phone microphone in + Bluetooth A2DP out**. It sets Android's preferred capture and playback routes through the system audio service. It does not unlock a new codec, increase Bluetooth bandwidth, or guarantee that the phone or voice app will honour the preference.

## Requirements

- Android 16 or 17 (API 36 or 37).
- [Shizuku](https://shizuku.rikka.app/) started with wireless debugging (ADB shell), not root.
- A classic Bluetooth headset exposing an A2DP output endpoint.
- The phone's built-in microphone.

A regular third-party app cannot set the system-wide preferred devices used by other apps. Android's public communication-device API controls routing for the app that calls it. Shizuku is therefore required for this system-wide routing approach; root is not required.

## Configure the Cloud III S over Bluetooth

1. Pair the Cloud III S with the phone using **Bluetooth**, not its 2.4 GHz USB dongle.
2. Open A2DP Keep, connect to Shizuku and grant its request.
3. Open **Advanced → Profiles** and create a profile.
4. Add **Phone mic** to the Mics list.
5. Add **Bluetooth A2DP · [headset name]** to Headphones. Do not choose the Bluetooth SCO endpoint.
6. Select this profile under **All apps**, or create an app override for Discord.
7. Start a voice chat and check the in-app route status/diagnostics. Confirm that Android reports the phone microphone and Bluetooth A2DP as the selected devices.

A2DP is exposed only in manual profiles. The existing **Automatic** and **All recordings** policies are unchanged. Keep the headset microphone out of this profile: selecting it normally requires HFP/SCO and defeats the purpose.

## Known limits

- This is a system routing preference, not a forced codec switch. The voice app, Android audio policy, REDMAGIC firmware or Bluetooth stack can still override or reject it.
- Some Android builds suspend A2DP while communication mode is active. If the endpoint is rejected or disappears, Shizuku cannot force the headset firmware to keep it active.
- Cellular calls (`MODE_IN_CALL`) are not guaranteed; the target is app voice chat.
- The A2DP route may use SBC or AAC depending on the phone/headset negotiation. This app does not select the Bluetooth codec.
- The Cloud III S Bluetooth connection is not LE Audio. Do not expect LC3 or LE Audio call quality from this profile.
- The app does not record or transmit your audio. Read [PRIVACY.md](PRIVACY.md).

## REDMAGIC 11 Pro compatibility

The app targets Android 16/API 36, but there is not yet a verified Cloud III S + REDMAGIC 11 Pro Bluetooth A2DP-in-voice-chat result. Emulator tests verify the hidden routing calls, not the phone vendor's Bluetooth policy or a real headset. Please treat physical-device support as experimental until the live route status confirms A2DP remains selected during a voice chat.

## Build

The project uses the Gradle wrapper and Nix development environment. On Linux with Nix:

```sh
nix develop -c ./check
```

The debug APK is written under `app/build/outputs/apk/debug/app-debug.apk`. GitHub Actions also provides a manual **Check** workflow that uploads the APK as an artifact.

## Credits and licence

A2DP Keep is a derivative of [meatcar/Split Voice](https://github.com/meatcar/split-voice). Original copyright notices and the Apache-2.0 licence are retained. See [LICENSE](LICENSE), [NOTICE](NOTICE), and [THIRD_PARTY_NOTICES](THIRD_PARTY_NOTICES).
