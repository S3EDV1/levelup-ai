# LevelUp AI — pre-code plan, direction-agnostic half

Companion to `UI-REDESIGN-STITCH-BRIEF.md` §9 items 7 and 8. Covers only the parts of the
implementation map and the test plan that are the same whichever of the three directions (A coach
strip, B dock, C single target) gets picked. Everything that depends on the pick is listed in
section 4 as an open branch and is not decided here.

Status: document only. No production Kotlin, Compose, navigation, dependency, Gradle or Paparazzi
baseline has been touched. Nothing committed or pushed. Evidence base: branch `implementation` at
`aef562a`, files cited by path.

---

## 1. Shared composer and assistant state

### What the code does today

- `ui/components/LevelUpComposer.kt` is the only composer, used by four screens: chat, floating
  window, side panel, bottom sheet. Voice mode does not use it (`grep LevelUpComposer(` gives
  ChatScreen:108, FloatingWindowScreen:138, SidePanelScreen:143, BottomSheetScreen:122).
- The "voice first" difference is one boolean (`voiceFirst`, line 55) that hides the send button
  (line 104) and fills the mic instead (line 100). The screen's voice state is not represented
  anywhere: there is no state for listening, thinking, speaking or error, so every state looks the
  same as idle.
- `onSend` defaults to an empty lambda (line 56) and the send control is always enabled and always
  filled (line 109). A screen that has no send behaviour still shows a live green forward action.
  The brief forbids exactly this: a control that looks interactive with no defined behaviour.
- The field is a `BasicTextField` with `maxLines = 3` (lines 73, 78), no IME action, no keyboard
  options, no explicit text direction, and no semantics beyond the icon descriptions.
- Presentation mode is the navigation route (`navigation/Routes.kt`), so "which mode am I in" and
  "is the assistant busy" are two different mechanisms that do not know about each other.

### What changes, direction-agnostic

1. **One composer, one contract.** `LevelUpComposer` becomes `Composer`, taking a `ComposerState`
   rather than a `voiceFirst` flag:

   ```
   sealed interface ComposerState {
     data object Idle
     data object Empty            // field empty, send disabled
     data object Composing        // field has text
     data class Recording(elapsedMs: Long)
     data object Thinking
     data class Speaking(elapsedMs: Long)
     data class Failed(reason: ComposerError)
   }
   ```

   `ComposerError` covers the cases the brief names: microphone denied, microphone unavailable,
   capture not active, network or model failure, invalid credential.

2. **Every state has an exit.** Send is disabled when the field is empty; the mic has a stop
   action while recording; `Thinking` carries cancel; `Speaking` carries stop; `Failed` carries a
   retry and a "type instead" action. No permanent spinner, no endless waveform.

3. **State holder separate from layout.** `ui/state/AssistantSessionState.kt` holds the transcript,
   the composer state and the busy flag; `ui/state/PresentationMode.kt` holds the mode and its
   collapse/dismiss state. Both are plain Compose state holders, unit-testable without a device.
   Layout stays in the screen composables, which is why this file does not say where anything sits.

4. **One entry point for mode changes.** `navigation/LevelUpApp.kt` keeps the routes, but the mode
   menu and the mode chip both write to `PresentationMode` so a mode change is one code path, not
   two navigation calls.

### Platform work this needs (not UI styling, and not done yet)

- Microphone permission request and `AudioRecord` capture: absent from the codebase.
- Speech output: absent.
- Gemini credential handling exists only as `data/LiveCredential.kt` and `LiveCredentialStore.kt`;
  no network call and no error mapping for an invalid or missing credential.
- MediaProjection capture and `WindowManager` overlays: absent. Every mode today is a screen, not
  an overlay. Until that exists, the mode family is a visual proposal, not behaviour.

### Done when

Composer states render from `ComposerState` only, no screen passes a boolean to change the
composer's actions, and every state above is reachable in a Paparazzi render and a Compose test.

---

## 2. Arabic RTL, long text, and mixed content

### What the code does today

- `res/` contains `values` only. There is no `values-en`, no `resConfigs`, no locale config in the
  manifest, and 130 strings in one Arabic file. English LTR is therefore not a shipped layout
  today, whatever the brief's product intent says. This must be stated honestly in the review.
- `AndroidManifest.xml` sets `android:supportsRtl="true"`, and the type scale in
  `ui/theme/Type.kt` uses `FontFamily.Default` with loose Arabic line heights (for example
  bodyMedium 15sp / 24sp). No font file is bundled, so the Arabic face is whatever the device
  provides. That is a real visual risk against the Stitch screens, which use Cairo.
- Text alignment is written as `TextAlign.Start` in the screens (for example
  `PermissionsScreen.kt:64`), which is correct for both directions, but there is no rule preventing
  a hard-coded `End` or a `Row` reversal from being added later.

### What changes, direction-agnostic

1. **Bidi policy, written down and tested.** One short rule set: user text and assistant text use
   `TextAlign.Start`; timestamps, counters and versions use `TextAlign.End` with
   `LocalLayoutDirection`-aware placement; mixed runs (Arabic with Latin game names such as
   "Subway Surfers", Western digits inside Arabic sentences) are wrapped with
   `BidiFormatter`/`unicodeWrap` where the run boundary is ambiguous.
2. **Long text.** Every text slot gets a declared `maxLines` and `overflow` rule, and the rule is
   tested with the longest real string in the app plus a synthetic 3x expansion. Where the text
   must not truncate (an instruction during gameplay), the container grows and the surrounding
   layout yields, which is a layout decision and therefore a branch item.
3. **Font scale.** Layouts are checked at fontScale 1.0, 1.5 and 2.0. Anything that breaks at 1.5
   is a bug, not a variant.
4. **Locale scaffolding.** Add `values-en` with the same keys, `resConfigs("ar", "en")`, and a test
   that fails when a key exists in one locale and not the other. The other three planned languages
   (Russian, Chinese, Dutch) stay out of scope but the string test is written so adding them is
   mechanical.

### Platform work

None. This is resources, layout and test work.

### Done when

Both directions render every screen without a hard-coded side, no string truncates mid-word in
Arabic, the longest string and 2x font scale both pass, and the locale key test is green.

---

## 3. Keyboard at narrow widths

### What the code does today

- `MainActivity.kt` calls `enableEdgeToEdge()` and nothing else. There is **no `imePadding` in the
  whole app** (`grep -rn imePadding` returns nothing), and only `statusBarsPadding` is used, on
  three screens and the header. The activity does declare
  `android:windowSoftInputMode="adjustResize"`, but with edge-to-edge the window draws behind the
  keyboard and no inset is consumed, so the composer is still covered and the bottom actions still
  sit under the gesture bar.
- Nothing in the layout handles a device narrower than a Pixel 6.

### What changes, direction-agnostic

1. Insets are consumed once, at the screen container: `Modifier.systemBarsPadding()` plus
   `Modifier.imePadding()`, and the transcript takes `WindowInsets.ime` as bottom padding so the
   last message stays visible above the keyboard instead of the whole screen shrinking.
2. Keep `adjustResize` (already declared) and make the insets it produces actually reach the
   layout. The attribute alone changes nothing while the app draws edge-to-edge.
3. A narrow-width rule: at 320dp the composer keeps its 52dp field and its controls, and the
   transcript loses width, never the reverse. No control shrinks below `Sizes.minTarget` (44dp).
4. Keyboard-open state is a first-class render, not a manual check: it appears in the Paparazzi
   matrix as its own case with a fixed IME inset.

### Platform work

None beyond consuming the insets correctly; the manifest attribute is already there.

### Done when

Composer and its actions stay visible and tappable with the keyboard open at 320dp width, and a
render proves it.

---

## 4. Accessibility: focus order, semantics, touch bounds

### What the code does today

- Zero `testTag` in the app, so no test can target a node stably.
- `contentDescription` is only set on icon controls (for example `CircleControl` in
  `LevelUpComposer.kt:135`). Rows, cards and switches carry no role, no state description and no
  heading semantics. A TalkBack user hears a list of unlabelled containers.
- Touch sizes are declared as tokens (`Sizes.minTarget = 44.dp`, `topBarTarget = 48.dp`) and
  `ThemeTokensTest` asserts the tokens, but nothing asserts the rendered nodes.
- Contrast is genuinely tested (`ThemeTokensTest` checks LiveGreen at 7:1 and the fill label at
  4.5:1), so contrast is the one accessibility axis that is already covered by a test.

### What changes, direction-agnostic

1. **Focus order defined per screen, not inherited.** The order is: header and its dismiss, the
   live status, the guidance or transcript, the composer field, the composer actions, the mode
   control. Implemented with explicit `focusRequester`/`focusProperties` where the visual order and
   the reading order diverge (RTL especially).
2. **Semantics on the primitives.** One `LevelUpSurfaceRow`-style modifier or wrapper that adds
   `role`, `stateDescription` (on/off, selected, live) and `heading()` where a heading is a heading.
   State is never carried by colour alone: the live dot gets a text label, the switch gets a state
   description, the marker set gets names.
3. **Stable tags.** `Modifier.testTag` on every interactive node, named by intent
   (`composer_field`, `composer_send`, `composer_mic`, `mode_chip`, `guidance_text`), so the
   Compose tests and the instrumentation walk can target them.
4. **Touch bounds asserted at render time**, not only in tokens: every clickable node is at least
   44x44dp in the rendered tree.

### Platform work

None. TalkBack behaviour on a real device is the only thing a device test adds.

### Done when

A TalkBack traversal of each screen reads in the order above with no unlabelled control, every
clickable node measures at least 44dp, and the tests assert it rather than a reviewer checking by
hand.

---

## 5. Capture consent states, as visual mock and test cases until Android behaviour exists

MediaProjection and the overlay permission do not exist in this codebase, so these are design and
test artefacts only. Say so in the review; do not imply a working capture.

### The states to cover

| state | what the user sees | what the app knows |
| --- | --- | --- |
| not asked yet | first-run ask, both permissions named with what they are for | neither granted |
| asked, screen permission denied | one honest line, a retry action, and the app continues without capture | screen denied, overlay maybe granted |
| overlay permission denied | the same pattern, separately named | overlay denied |
| both granted, capture idle | "الالتقاط متوقف" with a start action | granted, not capturing |
| capturing | live mark, stop action, elapsed time | granted, capturing |
| capture revoked mid-session (system stops it) | the live mark drops to idle with one line saying why | granted, not capturing, reason recorded |
| capture unavailable on this device or OS level | capability named as unavailable, no dead control | unavailable |
| credential missing or invalid | named separately from capture, with a settings route | capture unaffected |

### What ships now, without Android work

- A `CaptureStatus` model (`Unasked`, `Denied(kind)`, `Granted`, `Idle`, `Capturing(since)`,
  `Revoked(reason)`, `Unavailable`) and a preview screen or preview composable that renders each
  state from fake data. This is the "visual mock" the brief asks for.
- Test cases per state in the plan below. The instrumentation test can drive the fake model; the
  real permission flow is marked as blocked until MediaProjection and `SYSTEM_ALERT_WINDOW`
  handling land.

### Honesty rule

Every screen that shows a live mark, a capture frame or a voice state must render it from
`CaptureStatus`/`ComposerState`. A static mock of a live state in production code is a defect, not
a placeholder.

---

## 6. Test plan

### 6.1 Paparazzi matrix (renders, no device)

Device configs, each applied to every screen:

| axis | values | why |
| --- | --- | --- |
| direction | `ar-rSA` RTL, `en-rUS` LTR | the brief's first-class requirement; today only Arabic is rendered |
| width | Pixel 6 (411dp), narrow 320dp | narrow-width rule |
| height | Pixel 6, tall 2000px (already exists as `TallScreensTest`) | scroll-to-end screens |
| font scale | 1.0, 1.5, 2.0 | Arabic line heights break first at 1.5 |
| keyboard | closed, open (fixed IME inset) | the composer must stay visible |
| state | per screen: empty, loading, error, permission-denied, long text | the brief's mandatory states |

Rules: no baseline is overwritten without inspecting the new PNG and stating the intended change;
new baselines are added for the new cases only; the existing `08-settings.png` mismatch already
found in the audit stays unresolved until the direction is approved, because resolving it means
changing a golden file.

### 6.2 Unit tests (JVM, fast)

- `ComposerStateTest`: every state has an exit action; send is disabled when the field is empty;
  recording to thinking to speaking to idle is the only legal progression; failure is recoverable.
- `PresentationModeTest`: one code path for mode change; dismiss always returns to chat.
- `CaptureStatusTest`: revoked mid-session lands in `Revoked` with a reason and is recoverable.
- `StringsParityTest`: same key set in `values` and `values-en`.
- `ThemeTokensTest` (exists): keep, and extend with the touch-bound token rule already there.

### 6.3 Compose UI tests (instrumentation, smallest relevant set)

- Focus order: the traversal list for chat and for one mode equals the defined order.
- Touch bounds: every node tagged interactive has height and width at least 44dp.
- Semantics: every interactive node has a role or a label; no unlabelled container is focusable.
- Keyboard: with the IME visible, the composer field and its actions are displayed
  (`assertIsDisplayed`) at 320dp.
- RTL: run the same assertions with `ar-rSA` and `en-rUS` qualifiers, asserting placement by
  layout direction rather than by hard-coded coordinates.
- Capture consent: each `CaptureStatus` value renders its line and its one action, driven by fake
  data.
- The existing `LevelUpFlowE2ETest` walk stays as the end-to-end smoke, extended with the composer
  state assertions once the states exist.

### 6.4 Accessibility checks

- TalkBack traversal read on a device for chat, one mode, permissions and settings, recorded as
  text in the review package.
- Font scale 2.0 render for the same four screens.
- Contrast stays token-tested; add a check that no text uses `PrimaryFill` as its colour (the token
  comment forbids it, no test enforces it).

### 6.5 Explicitly blocked until Android work lands

- MediaProjection consent dialog and the real capture lifecycle.
- `SYSTEM_ALERT_WINDOW` overlay behaviour, including drag, resize, collapse and dismiss.
- Microphone capture and speech output.
- Gemini network calls and their error mapping.

These are listed in the review as not verifiable, not as passing.

---

## 7. Open branches (deliberately undecided here)

Everything below depends on the direction and is marked A / B / C in the review package. Nothing in
sections 1 to 6 chooses between them.

1. **Where the composer sits.** A: inside the coach strip at the bottom band. B: inside the dock,
   above the live window. C: hidden until summoned, voice first.
2. **How the assistant's text is presented.** A: one line in the strip, expandable. B: a message
   list inside the dock. C: a single instruction over the target, nothing else.
3. **Guidance geometry and the game's visible area.** A: the strip never covers the centre.
   B: the live window takes the top third. C: the target ring is the only overlay.
4. **Voice state geometry.** A: the strip changes contents per state. B: the dock's mic area
   changes. C: the compass ring becomes the capture ring.
5. **Mode containers.** Floating window, side panel and bottom sheet keep the same design language
   in all three directions, but their size, inset, corner geometry and where the strip sits inside
   them is a branch.
6. **Capture consent placement.** The states in section 5 are fixed; whether the ask is a full
   screen, a sheet, or a strip message is a branch.
7. **Truncation policy where space is tight.** Which text yields first (instruction, transcript,
   suggestions) is a branch.
8. **Type ramp per direction.** The Stitch screens use Cairo at sizes above the current
   `Type.kt` ramp; whether the ramp changes globally or per component is a branch.

---

## 8. Order of work after approval

1. Land the shared pieces with no visual change: `ComposerState`, `AssistantSessionState`,
   `PresentationMode`, semantics and tags, insets. Tests for each.
2. Apply the approved direction to chat, radar and voice, one screen per change, each with its
   render in the matrix.
3. Align the three modes to the same system.
4. Supporting screens last.
5. Add `values-en` and the locale key test.
6. Only then touch the goldens, one intended visual change per commit, each explained.

No step in this plan starts before the user picks A, B or C.
