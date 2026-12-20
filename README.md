# Unknown Caller Blocker

An Android app that blocks every call from a number outside your contacts. Your phone app stays the same.
The app needs Android 11 or later, because Android 10 can pass contacts to a screening app and they would be blocked.

[Website](https://jabuta.github.io/unknown-caller-blocker/) | [Sitio en español](https://jabuta.github.io/unknown-caller-blocker/es/) |
[Download](https://github.com/jabuta/unknown-caller-blocker/releases/latest) |
[Privacy policy](https://jabuta.github.io/unknown-caller-blocker/privacy/)

## Install

1. Download [the app](https://github.com/jabuta/unknown-caller-blocker/releases/latest/download/unknown-caller-blocker.apk) on the phone and open the file.
2. Allow the install when Android asks about unknown sources.
3. Open the app, tap **Turn on**, and choose Unknown Caller Blocker in the Android prompt.

Play Protect may ask to scan the app. The install may fail with "couldn't install" if you decline the scan.

## Behaviour

| Caller | Result |
|---|---|
| In your contacts | Rings as usual. Android never wakes the app. |
| Not in your contacts | Blocked. The call appears in the call history, with no missed call notification. |
| Hidden number | Blocked in tests on Android 11 and 16. Android's documentation says screening apps may never receive these calls, so keep the setting of your phone app on too. |
| Emergency services calling back after an emergency call | Rings when the phone is in emergency callback mode, because Android skips all screening then. |
| Anyone, after a restart and before the first unlock | Rings, because Android cannot start the app yet. |
| WhatsApp, Signal and other internet calls | Not affected. |

Your carrier may send a blocked caller to voicemail.

**Pause** lets every caller ring until you tap **Resume**. Android allows one caller ID and spam app at a
time, so your phone app's own spam screening stays off while this app is selected, also during a pause.

The app cannot tell whether Google recognises a caller. Android leaves the caller's name blank when it asks a
screening app about a call.

## Battery and privacy

The app has no background service, no timers, no network access and no permissions. Android starts it when
a call from outside your contacts arrives and releases it after the answer.

## Build

You need JDK 21 and the Android SDK (platform 36). Set `JAVA_HOME` and `ANDROID_HOME` to their folders, then run:

```bash
./gradlew bundleRelease assembleRelease
```

Do not add the `READ_CONTACTS` permission. Android filters out contacts before calling the app only while
the app does not hold it, and `ScreeningService` relies on that.

The key for Google Play is not in this repository. The build signs the app with your own debug key if it finds no
upload key. That build works on your phone, but Google Play rejects it.

## License

Copyright (C) 2026 jabuta

This program is free software: you can redistribute it and/or modify it under the terms of the GNU General
Public License as published by the Free Software Foundation, either version 3 of the License, or (at your
option) any later version. It comes with no warranty. See [LICENSE](LICENSE) for the full text.

The website uses the Archivo typeface under the [SIL Open Font License](docs/assets/archivo-license.txt).
