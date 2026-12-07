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
designed and built:

| # | Screen | Source |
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

The design system, and the rules it encodes, are in `DESIGN.md`. The ten design
renders are in `design/` and ten screenshots captured from the running app are in
`screens/`. Read `DESIGN.md` before changing colour, type, spacing or any screen
layout: the constraints in it are deliberate and are enforced by tests.

## Status right now

The UI stage is done and it renders. What exists:

- all ten screens, in Arabic RTL, drawn over a stand-in game frame
- one navigation graph covering the ten screens and the mode menu
- a design-token layer (colour, type, spacing) and tests that hold it
- Paparazzi screenshot tests that render every screen to a PNG without a device

What does not exist yet: no screen capture, no overlay service, no model call, no
persistence. Buttons and toggles move between screens and flip local state; the
conversation, the session log and the settings values are designed copy from
`res/values/strings.xml`. Nothing talks to Gemini yet.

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
| compileSdk / targetSdk / minSdk | 35 / 34 / 26 |

AGP stays on 8.6.1 because Paparazzi 1.3.5, which does the rendering without a
device, is pinned to that line. Do not bump AGP without checking Paparazzi first.

## Build

The wrapper is committed, so no separate Gradle install is needed. You do need a
JDK 17 and an Android SDK with platform 35.

```
./gradlew :app:assembleDebug          # debug APK
./gradlew :app:testDebugUnitTest      # unit, navigation and theme-token tests
./gradlew :app:recordPaparazziDebug   # render every screen to app/src/test/snapshots/images/
./gradlew :app:verifyPaparazziDebug   # fail if a render differs from the committed PNG
```

The debug APK lands at `app/build/outputs/apk/debug/app-debug.apk`.

`recordPaparazziDebug` is how a UI change is checked here. It renders each screen at
Pixel 6 size and writes one PNG per screen; those PNGs are committed, so a change in
layout shows up as a changed image in the diff. After an intended visual change, run
record and look at the images. After a change that should not move anything, run
verify.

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
  navigation/Routes.kt         the ten routes, in flow order
  navigation/LevelUpApp.kt     nav host and the mode menu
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
app/src/test/snapshots/images/ the committed renders
design/                        the ten design renders, plus design/README.md
screens/                       the ten screens captured from the running app
DESIGN.md                      the design system and its rules
```

## The Gemini credential

No key is needed to build, test or render this repository, and none is present in
it. The app has to build and run with no key at all; without one it behaves as it
does today.

The key belongs to the person using the app, and they enter it in the app itself:
settings, the "مفتاح Gemini" card (screen 8). They paste it once, press "حفظ", and
the card reads "مفيش مفتاح لسه" until a key is stored. It is kept on the device in
encrypted storage (`EncryptedSharedPreferences`, via
`androidx.security:security-crypto`); it is not sent anywhere except the model
endpoint it is for.

It must never be committed, never be written to `local.properties`, and never be
baked into `BuildConfig` or a resource from a file in this tree. This repository is
public. If `SettingsScreen.kt` has no key row when you read it, the design is ahead
of the code: `screens/08-settings.png` shows the row as it is meant to look, and
`DESIGN.md` carries the system it is drawn from.

Rules to keep:

- no key, token or account secret in the tree, in any file, including test data
- no `BuildConfig` field that a committed file could fill with a secret
- the app must build and run with no key at all; without one, the screens behave as
  they do today

## What is not done yet

In the order the design expects them:

1. **Screen capture.** `MediaProjection` feeding the game frame. Today
   `ui/components/CaptureBackdrop.kt` draws a night road and skyline as a stand-in.
   No game art is bundled and none can be.
2. **The overlay service.** The four modes (radar, floating window, side panel,
   bottom sheet) are screens inside the app. They are meant to be a foreground
   service drawing over another app, with the "display over other apps" permission
   and a persistent notification.
3. **The Gemini Live session.** The model connection behind the chat, plus the log
   that screen 7 reads. Nothing calls a model today.
4. **Real permissions.** Screen 10 shows the first-run permission copy; it does not
   request anything. Screen 8 shows the permission rows as on; they are static.
5. **Persistence.** Settings and chat history are `remember` state and reset on
   restart. The clear-chats confirm deletes nothing.
6. **Localisation.** Arabic only. `res/values/` is the Arabic default; other
   languages become `res/values-xx` folders. Text in code is avoided for this
   reason: strings live in `strings.xml`.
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
  `ScreenShotsTest.kt`, and its PNG committed.
