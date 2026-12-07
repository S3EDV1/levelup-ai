# LevelUp AI - Android app

Setup, build commands and current status: [SETUP.md](SETUP.md).

Kotlin + Jetpack Compose, Arabic first, RTL. The ten designed screens are built.

**It renders.** Every screen in this repo has been rendered and inspected as an
image, not just compiled: `./gradlew :app:recordPaparazziDebug` writes one PNG per
screen to `app/src/test/snapshots/images/`. The screenshots in this folder are
those renders.

## The ten screens

| # | Screen | File |
| --- | --- | --- |
| 1 | Main chat | `ui/screens/chat/ChatScreen.kt` |
| 2 | Read state and privacy | `ui/screens/readstate/ReadStateScreen.kt` |
| 3 | Radar mode | `ui/screens/modes/RadarScreen.kt` |
| 4 | Floating window | `ui/screens/modes/FloatingWindowScreen.kt` |
| 5 | Side panel | `ui/screens/modes/SidePanelScreen.kt` |
| 6 | Bottom sheet | `ui/screens/modes/BottomSheetScreen.kt` |
| 7 | Session log | `ui/screens/sessionlog/SessionLogScreen.kt` |
| 8 | Settings | `ui/screens/settings/SettingsScreen.kt` |
| 9 | Markers preview | `ui/screens/markers/MarkersScreen.kt` |
| 10 | First-run permissions | `ui/screens/permissions/PermissionsScreen.kt` |

Navigation is a single nav host (`navigation/LevelUpApp.kt`). The mode chip in each
header is the only mode control; it opens the list of the four modes plus the log,
the markers screen and settings. Screens 1 to 6 and 9 are drawn over a game frame.

## What is real and what is standing in

- The game frame is a slot. `CaptureBackdrop` draws a night road and skyline so the
  screens can be reviewed; at runtime the same surface is the user's own screen
  capture. No game art is bundled, and none can be.
- The conversation, the log and the settings values are the designed copy, held in
  `strings.xml`, wired to local state. Nothing talks to a model yet.
- Buttons and rows are wired to navigation and to local toggles. The MediaProjection
  capture, the overlay service behind the four modes, and the Gemini Live session
  are the next build stage, not present here.

## Design system, and the rules it encodes

Colour (`ui/theme/Color.kt`):

- base `#101014`, containerLow `#17191B`, cards and fields `#222528`,
  outline `#34393E`, card edge `#32363B`
- `PrimaryFill #1B7A43`: the forward action's fill only. 3.2:1 on graphite, so it is
  never text, an icon colour or an outline label. Its label is `#F4FBF7` (5.1:1).
- `LiveGreen #2ECC71`: live marks and the live row only, 8:1 on graphite.
- `WarningLabel #E66E77`: label and accent edge only, never a filled button. The
  destructive confirm is a dark red container with that label colour.

Other rules enforced in code:

- one forward action per screen, and it is the only filled control on it; stop,
  pause and cancel are tonal
- 44dp minimum control size, top-bar controls 44dp visual inside a 48dp target
- 8dp grid; every gap is a multiple of 4
- Arabic-Indic digits in prose, Latin digits for times and version strings
- the header carries a top scrim over the game frame; the frame itself is never
  blurred, only the radar spotlight mask dims outside its circle
- "إرشاد فقط — أنت من تتحكم" sits inside the container directly above the bottom
  action area on every screen that has one

## Layout

```
app/src/main/java/ai/levelup/app/
  MainActivity.kt
  navigation/     Routes.kt, LevelUpApp.kt (nav host, mode menu)
  ui/theme/       Color.kt, Type.kt, Dimens.kt, Theme.kt
  ui/components/  header + mode chip, buttons, cards, composer, capture backdrop
  ui/screens/     one folder per screen
app/src/test/java/ai/levelup/app/ScreenShotsTest.kt   the render harness
```

## Build and render

```
./gradlew :app:assembleDebug          # APK
./gradlew :app:recordPaparazziDebug   # one PNG per screen
```

Toolchain is pinned: AGP 8.6.1, Gradle 8.7, Kotlin 2.0.21, compileSdk 35, minSdk 26.
AGP 8.6.1 rather than 8.7.x because Paparazzi 1.3.5, which does the rendering
without a device, is pinned to that line. Android Studio will pick the rest up.

## The Gemini key

The app reads its Live API credential from one place: `data/LiveCredential.kt`. He
pastes the key once on the settings screen and it is stored in
EncryptedSharedPreferences, backed by the Android keystore. The key is never compiled
in, never in this repo, and never logged.

One wiring step is still open: the settings screen takes a `LiveCredentialStore` and
defaults to the in-memory one, so a key typed there is not yet kept across a restart
until `LiveCredential` is passed in from `LevelUpApp`. `SETUP.md` spells that out.

This is not a production setup. A key held on a device is a key held on a device, and
this build exists to get a working session tonight. The production route is Firebase AI
Logic with App Check, or server-minted ephemeral tokens; either one replaces that class
and nothing else.

## The model

One constant, `LiveCredential.MODEL`, currently `gemini-3.5-flash-lite`. The Lite models
carry the free tier that a chat app can actually live on: 500 requests a day at 15 a
minute. The Flash models on the free tier are 5 a minute and 20 a day, which one
conversation eats.

The daily cap belongs to the Google Cloud project, not to the key, so a second key from
the same project shares the same 500. It resets at midnight Pacific.

## Next

1. MediaProjection capture feeding the game frame.
2. The overlay service behind the four modes (radar, window, panel, sheet).
3. The Gemini Live session, and the log that screen 7 reads.
4. Real permission requests behind screen 10.
