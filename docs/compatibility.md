# Compatibility

A2DP Keep is an experimental fork of Split Voice. It changes system-wide routing through hidden Android audio APIs, so results depend on the phone, Android version, Bluetooth stack, voice app and headset.

## What the app expects

- Android 16 or 17 (API 36 or 37).
- Shizuku started over wireless debugging, not root.
- A built-in phone microphone and a connected Bluetooth A2DP output endpoint.
- A manual profile with the phone microphone selected as input and the A2DP endpoint selected as output.

## Verified by automation

The Instrumented GitHub Actions workflow runs on Android 16 and 17 emulators. It checks that the hidden audio service calls still exist and that routing state can be inspected and changed as the shell user. Unit tests cover device selection and profile planning.

Emulators do not contain real Bluetooth radios, headset firmware or the REDMAGIC audio policy. A passing emulator workflow is not proof that A2DP will remain active during a real voice chat.

## HyperX Cloud III S Wireless

HyperX lists Bluetooth 5.3, A2DP and HFP profiles, and SBC/MPEG-2/AAC-LC codecs for this headset. The proposed profile is **Phone mic + Bluetooth A2DP output**. The headset microphone should not be selected because that normally requests HFP/SCO. The headset does not list LE Audio/LC3.

## REDMAGIC 11 Pro

Target Android level is API 36, which matches the Android 16 target. **Real-device compatibility is not yet verified.** A successful emulator check does not test whether REDMAGIC's vendor audio policy keeps the Cloud III S's A2DP endpoint connected while an app enters communication mode.

## Reports

| Phone | Android | Headset | Result |
| --- | --- | --- | --- |
| No real-device reports yet | | | |

To report a result, copy diagnostics from the app during an active voice chat. Diagnostics exclude device addresses and names. Record whether the requested and actual output remain Bluetooth A2DP, and whether the input remains the phone microphone.

## Limitations

A2DP is available only in manual profiles and intentionally excluded from Automatic. Android or the voice app can override the preference. Some devices suspend A2DP during communication mode; Shizuku cannot override a Bluetooth stack or headset firmware restriction. Cellular telephony calls are not guaranteed.
