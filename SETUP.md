# Setup

Everything needed to build, run and continue work on this repository. Written for a
reader who has never seen the project.

## What this is

LevelUp AI is an Android app: a game-coaching assistant that sits over a game the
user is playing. The user shares their screen, asks for help in Arabic, and the app
answers in text and voice while showing guidance on top of the game, never playing
for them. The standing rule on every screen is "إرشاد فقط — أنت من تتحكم" (guidance
only, you stay in control).

It is Kotlin with Jetpack Compose, Arabic first and right to left. Ten screens are
designed, and all ten are built. An eleventh, voice mode, hangs off the composer.
There are eleven routes in total.

| # | Screen | Source |
| --- | --- | --- |
| 1 | Main chat | `ui/screens/chat/ChatScreen.kt` |
| 2 | Read state and privacy | `ui/screens/readstate/ReadStateScreen.kt` |
| 3 | Radar mode | `ui/screens/modes/RadarScreen.kt` |
| 4 | Floating window | `ui/screens/modes/FloatingWindowScreen.kt` |
| 5 | Side panel | `ui/screens/modes/SidePanelScreen.kt` |
| 6 | Bottom sheet | `ui/screens/modes/BottomSheetScreen.kt` |
| 7 | Session log | `ui/screens/sessionlog/SessionLogScreen.kt` |
| 8 | Settings, with the Gemini key row | `ui/screens/settings/SettingsScreen.kt` |
| 9 | Markers preview | `ui/screens/markers/MarkersScreen.kt` |
| 10 | First-run permissions | `ui/screens/permissions/PermissionsScreen.kt` |
| 11 | Voice mode | `ui/screens/voice/VoiceModeScreen.kt` |

The design system, and the rules it encodes, are in `DESIGN.md`. The ten design
renders are in `design/` and ten screenshots captured from the running app are in
`screens/`. Read `DESIGN.md` before changing colour, type, spacing or any screen
layout: the constraints in it are deliberate and are enforced by tests.

## Status right now

The UI stage is done and it renders. What exists:

- eleven screens, in Arabic RTL, drawn over a stand-in game frame
- one navigation graph: eight screens on the main path, three hanging off it
  (markers, read state, voice)
- the settings screen's Gemini key row, wired to the encrypted credential store
  (`data/LiveCredential.kt`, `data/LiveCredentialStore.kt`,
  `data/EncryptedLiveCredentialStore.kt`), so a saved key survives a restart
- a design-token layer (colour, type, spacing) and tests that hold it
- Paparazzi screenshot tests that render every screen to a PNG without a device
- an end-to-end instrumentation test that walks the installed app from first launch
  to settings

What does not exist yet: no screen capture, no overlay service, no model call, no
chat or log persistence. The conversation, the session log and the settings values
are designed copy from `res/values/strings.xml`, wired to local state.

## Toolchain

Versions are pinned in the Gradle files and should stay pinned; this is a base to
build on, not a place to chase the newest number.

| Piece | Version |
| --- | --- |
| JDK | 17 (`sourceCompatibility`/`jvmTarget` are 17) |
| Gradle | 8.7, via the committed wrapper (`gradle/wrapper/`) |
| Android Gradle Plugin | 8.6.1 |
| Kotlin | 2.0.21, with the Compose compiler plugin |
| Compose BOM | 2024.12.01 |
| Paparazzi | 1.3.5 |
| security-crypto | 1.1.0-alpha06 (EncryptedSharedPreferences) |
| compileSdk / targetSdk / minSdk | 35 / 34 / 26 |

AGP stays on 8.6.1 because Paparazzi 1.3.5, which does the rendering without a
device, is pinned to that line. Do not bump AGP without checking Paparazzi first.

## Build

The wrapper is committed, so no separate Gradle install is needed. You do need a
JDK 17 and an Android SDK with platform 35.

```
./gradlew :app:assembleDebug           # debug APK
./gradlew :app:testDebugUnitTest       # unit, navigation and theme-token tests
./gradlew :app:recordPaparazziDebug    # render every screen to app/src/test/snapshots/images/
./gradlew :app:verifyPaparazziDebug    # fail if a render differs from the committed PNG
./gradlew :app:connectedDebugAndroidTest   # the end-to-end walk, on a device or emulator
```

The debug APK lands at `app/build/outputs/apk/debug/app-debug.apk`.

`recordPaparazziDebug` is how a UI change is checked here. It renders each screen at
Pixel 6 size and writes one PNG per screen to `app/src/test/snapshots/images/`; those
PNGs are committed, so a change in layout shows up as a changed image in the diff.
After an intended visual change, run record and look at the images. After a change
that should not move anything, run verify.

`connectedDebugAndroidTest` needs a running emulator or device and the app installed.
It drives the app through the flow and writes one PNG per step to the app's external
files dir; pull them with
`adb pull /sdcard/Android/data/ai.levelup.app/files/e2e`.

The Android SDK location comes from `sdk.dir` in `local.properties` (Android Studio
writes it) or from the `ANDROID_HOME` environment variable. `local.properties` is
git-ignored on purpose; it is a machine-local file and is never committed.

## Open in Android Studio

1. Android Studio (Ladybug or newer) with JDK 17 selected for Gradle.
2. File > Open, pick the repository root (the folder holding `settings.gradle.kts`).
   Do not open `app/` on its own: the root project is `LevelUpAI` and the single
   module is `:app`.
3. Let Gradle sync. It downloads the pinned Gradle 8.7 distribution on the first run.
4. Pick the `app` run configuration and a device or emulator on API 26 or newer.

Arabic renders correctly without extra setup: the Arabic strings are the default
resource set (`res/values/`), not a `values-ar` overlay, and the theme forces RTL.

## Module layout

One Gradle module, `:app`.

```
settings.gradle.kts            rootProject "LevelUpAI", includes :app
build.gradle.kts               plugin versions, all apply false
app/build.gradle.kts           android config and dependencies
app/src/main/java/ai/levelup/app/
  MainActivity.kt              hosts the theme and the nav host
  navigation/Routes.kt         the eleven routes; eight on the main path
  navigation/LevelUpApp.kt     nav host and the mode menu
  data/LiveCredential.kt       the Gemini key and model constant
  data/LiveCredentialStore.kt  the seam the settings screen writes through
  data/EncryptedLiveCredentialStore.kt  the store the app runs on (encrypted, on disk)
  ui/theme/                    Color.kt, Type.kt, Dimens.kt, Theme.kt
  ui/components/               header and mode chip, buttons, cards, composer,
                               capture backdrop, live status, chips, sheet handle
  ui/screens/<screen>/         one folder per screen
app/src/main/res/values/       strings.xml (Arabic, default), colors, themes
app/src/main/res/drawable/     the icon set
app/src/test/java/ai/levelup/app/
  ScreenShotsTest.kt           Paparazzi: one render per screen
  TallScreensTest.kt           renders for the long screens
  NavigationTest.kt            the route table
  ThemeTokensTest.kt           design-token rules
app/src/test/snapshots/images/ the committed renders: one per screen, plus the tall
                               settings render, named <package>_<Class>_<method>_<snapshot>.png
app/src/androidTest/java/ai/levelup/app/
  LevelUpFlowE2ETest.kt        the on-device walk, first launch to settings
  LiveCredentialPersistenceTest.kt  save, re-read, clear, no plaintext leak
design/                        the ten design renders, plus design/README.md
screens/                       the ten screens captured from the running app
DESIGN.md                      the design system and its rules
SETUP.md                       this file
```

## The Gemini credential

The app reads its Live API credential from one place: `data/LiveCredential.kt`. No
key is needed to build, test or render, and none is in this repository. The app has
to build and run with no key at all; without one it behaves as it does today.

The route: the person using the app opens settings, where a "مفتاح Gemini" card
(screen 8) holds a masked field, a "حفظ" button and a status line that reads
"مفيش مفتاح لسه" until a key is stored. They paste the key once. `LiveCredential`
stores it in `EncryptedSharedPreferences` (`levelup_secrets`, key `gemini_api_key`),
backed by the Android keystore, with AES256_SIV for keys and AES256_GCM for values.
`LiveCredential.read` is how a session gets it, `has` says whether one is there, and
`clear` removes it. The key is never compiled in, never in this repo, and never
logged.

The path is settings screen, then store, then `LiveCredential`, then the encrypted
file. `SettingsScreen` takes a `LiveCredentialStore`; `LevelUpApp` builds one
`EncryptedLiveCredentialStore` from the application context and passes it in, so the
app always runs on the encrypted store and a saved key survives a restart.
`LiveCredentialStore.InMemory` exists only so a screen can be rendered and tested
without the keystore; the app never uses it.

`LiveCredentialPersistenceTest` (androidTest) covers the promise: save through one
store, read it back through a fresh store built from the application context, clear
it, and check the value never appears in a plain preferences file. It compiles, but
it has not been run: there was no device to run it on. Treat it as unverified until
`./gradlew :app:connectedDebugAndroidTest` passes.

This is not a production setup. A key held on a device is a key held on a device, and
this build exists to get a working session. The production route is Firebase AI Logic
with App Check, or server-minted ephemeral tokens; either one replaces that class and
nothing else.

Rules to keep:

- no key, token or account secret in the tree, in any file, including test data
- no `BuildConfig` field that a committed file could fill with a secret
- no `local.properties` in the tree; it is machine-local and git-ignored
- the app must build and run with no key at all

## The model

One constant, `LiveCredential.MODEL`, currently `gemini-3.5-flash-lite`. The Lite
models carry the free tier a chat app can live on: 500 requests a day at 15 a minute.
Flash on the free tier is 5 a minute and 20 a day, which one conversation eats. The
daily cap belongs to the Google Cloud project, not to the key, so a second key from
the same project shares the same 500. It resets at midnight Pacific.

## What is not done yet

In the order the design expects them:

1. **Screen capture.** `MediaProjection` feeding the game frame. Today
   `ui/components/CaptureBackdrop.kt` draws a night road and skyline as a stand-in.
   No game art is bundled and none can be.
2. **The overlay service.** The four modes (radar, floating window, side panel,
   bottom sheet) are screens inside the app. They are meant to be a foreground
   service drawing over another app, with the "display over other apps" permission
   and a persistent notification.
3. **The Gemini Live session.** The credential layer, the encrypted store and the
   model constant are in place; nothing opens a session yet, and the log screen 7
   reads is designed copy. The persistence test that covers the store has not been
   run on a device yet.
4. **Real permissions.** Screen 10 shows the first-run permission copy; it does not
   request anything. Screen 8 shows the permission rows as on; they are static.
5. **Persistence.** Chat history, the session log and the settings toggles are
   `remember` state and reset on restart. The clear-chats confirm deletes nothing.
6. **Localisation.** Arabic only. `res/values/` is the Arabic default; other
   languages become `res/values-xx` folders. User-visible text lives in
   `strings.xml`, never in Kotlin.
7. **Release.** No signing config, no CI, no shrinker rules beyond the defaults, and
   `versionName` is `0.1.0`.

## Conventions to follow when adding code

- Strings go in `res/values/strings.xml`; no user-visible text in Kotlin.
- Arabic-Indic digits in prose, Latin digits for times and version strings.
- One forward action per screen, and it is the only filled control on that screen.
  Stop, pause and cancel are tonal, never filled.
- 44dp minimum control size; an 8dp grid, with every gap a multiple of 4.
- Colour comes from `ui/theme/Color.kt`. `PrimaryFill` is a fill only, never text,
  an icon colour or an outline label. `LiveGreen` is for live marks only.
  `WarningLabel` is a label and edge colour, never a filled button.
- Every screen that has a bottom action area keeps "إرشاد فقط — أنت من تتحكم" in the
  container directly above it.
- A new screen gets a route in `navigation/Routes.kt`, a Paparazzi render in
  `ScreenShotsTest.kt` with its PNG committed, and a place in `NavigationTest.kt`.
