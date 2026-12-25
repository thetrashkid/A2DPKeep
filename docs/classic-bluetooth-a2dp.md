# Classic Bluetooth A2DP profile output

## Why this exists

Classic Bluetooth generally separates high-quality media playback (A2DP) from bidirectional headset-call audio (HFP/SCO). A classic headset microphone is normally available through HFP/SCO, which causes the familiar call-mode quality reduction. A different microphone can allow Android to keep the A2DP playback endpoint for the call output, provided the phone and app accept that combination.

## Configuration

Create a manual profile with **Phone mic** as input and the Bluetooth headset's **Bluetooth A2DP** endpoint as output. Apply it to **All apps** or to a specific voice-app override. This sets system-level preferred devices for the `VOICE_COMMUNICATION` capture preset and the playback strategy used for `USAGE_VOICE_COMMUNICATION`. It does not replace the app's own device selection.

The A2DP endpoint is intentionally absent from the Automatic headphone list. This keeps existing automatic behaviour unchanged and makes the potentially incompatible route an explicit user choice.

## What to expect

- The phone microphone is used for outgoing speech if the voice app honours Android's preferred capture device.
- A2DP can provide stereo/high-quality playback if Android keeps the A2DP endpoint active during communication mode.
- Selecting the headset microphone usually requires HFP/SCO and defeats the purpose.
- If Discord or another app explicitly selects its communication device, that app may override the system preference. Check route status during a live call.
- Cellular telephony calls are outside the supported guarantee.

## Privilege requirement

Android's public `AudioManager.setCommunicationDevice()` API is for the calling application, not a way for an ordinary app to reroute unrelated apps. The system-wide preference methods used here live behind privileged audio-service access (`MODIFY_AUDIO_ROUTING`). A normal app cannot obtain this signature/privileged permission. Shizuku starts the routing helper as the Android shell user, which is why Shizuku is required but root is not.

## Headset-specific note

The original HyperX Cloud III Wireless is a 2.4 GHz USB-dongle product, not a Bluetooth headset. The Cloud III S Wireless adds classic Bluetooth 5.3 with A2DP and HFP; HyperX lists SBC/AAC, not LE Audio/LC3. If using the original Cloud III, connect the USB-C 2.4 GHz dongle to the phone instead. If using the Cloud III S over Bluetooth, this profile is an experiment; its USB-C 2.4 GHz dongle is the more predictable route.
