# Classic Bluetooth A2DP profile output

## Goal

Keep the headset connected over Bluetooth and try to preserve A2DP media playback during an app voice chat, while the phone's built-in microphone captures speech. This leaves the phone's USB-C port free for charging and does not require the headset's 2.4 GHz USB dongle.

## HyperX Cloud III S Wireless

HyperX specifies Bluetooth 5.3 with classic A2DP and HFP profiles, and lists SBC, MPEG-2 and AAC-LC codecs. It does not list LE Audio/LC3. A2DP is the headset's media playback profile; HFP/SCO is the bidirectional headset-call profile. The Cloud III S's Bluetooth path should therefore be tested with the phone mic + A2DP output combination, not with the headset microphone.

## Configuration

Create a manual profile with **Phone mic** as input and **Bluetooth A2DP · [headset name]** as output. Apply it to All apps or create an override for the voice app. Do not select **Bluetooth SCO** or the headset microphone. The A2DP endpoint is intentionally excluded from the Automatic headphone list so that existing automatic routing is unchanged.

## What to verify during a voice chat

1. A2DP remains connected after the voice chat starts.
2. Diagnostics show the phone microphone as the preferred/actual capture endpoint.
3. Diagnostics show Bluetooth A2DP as the preferred/actual playback endpoint.
4. The route remains A2DP for the duration of the call, rather than reverting to SCO.
5. The voice app does not show or choose a separate headset-call route.

A preferred-device report is not by itself proof that sound is reaching that device. Confirm the actual route and listen for the quality change during a real call.

## Privilege requirement

Android's public `AudioManager.setCommunicationDevice()` API applies to the calling app. The system-wide preferred-device methods used here require privileged audio-service access (`MODIFY_AUDIO_ROUTING`). An ordinary app cannot obtain that signature permission. Shizuku starts the routing helper as Android's shell user, which is why Shizuku is required but root is not.

## Limits

This is a route preference, not a codec unlock. Android audio policy, REDMAGIC's vendor implementation, the voice app or the Bluetooth stack can reject the A2DP route or suspend it when communication mode starts. A2DP playback may negotiate SBC or AAC; A2DP Keep does not force either codec. The Cloud III S does not list LE Audio/LC3. Cellular calls are not guaranteed.

No real Cloud III S + REDMAGIC 11 Pro hardware result has been verified yet. The Android 16/17 emulator workflow verifies routing API compatibility only; it cannot model a real Bluetooth connection.
