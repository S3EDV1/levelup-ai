# Design System: LevelUp AI

## 1. Visual Theme & Atmosphere
A quiet, confident game companion. The app lives on top of a game the user is already looking at, so the interface behaves like a coach standing slightly to the side: present, low-volume, never shouting over the screen. The atmosphere is a neutral graphite control room - carbon background, layered grey surfaces with no colour temperature of their own, off-white type, and exactly one bold green accent that marks the single action or live state on the screen. Nothing in the neutrals leans warm or cool; the only colour in the product is the green, and it appears once. Density 4 (daily-app balanced), variance 4, motion 5. Bilingual by construction: Arabic RTL and English LTR are two first-class versions of the same layout, not a mirror of one another.

## 2. Color Palette & Roles (Material 3 - graphite carbon)
**System name: جرافيت الكربون.** Graphite neutrals plus one real accent, a deep green. The neutrals carry no colour temperature; the green is the only colour in the product and it marks actions and live states only. Full Material 3 role set:

**Dark (the app theme):**
- **surfaceContainerLowest** (#121314) - the canvas: app background, the dimmed game behind it
- **surface** (#1B1D1F) - the default screen surface
- **surfaceContainerLow** (#17191B) - assistant messages, list rows, quiet cards
- **surfaceContainer** (#1B1D1F) - cards and grouped lists
- **surfaceContainerHigh** (#222528) - sheets, composer bar, raised controls
- **surfaceContainerHighest** (#2B2F33) - pressed and selected surfaces
- **onSurface** (#F0F2F3) - headings, message text, the wordmark
- **onSurfaceVariant** (#B4BCC2) - labels, metadata, timestamps, placeholders
- **outline** (#7E868D) - dividers, input outlines, icon strokes
- **outlineVariant** (#34393E) - the hairline inside cards and between rows
- **primary** (#1B7A43) with **onPrimary** (#F4FBF7) - the primary button fill only: send, primary buttons, filled action surfaces. #1B7A43 is never a text colour, an icon colour, or an outlined-button label on graphite, because it is only 3.5:1 against near-black.
- **live / active signal** (#2ECC71) - the logo green, reserved for live and active states: the active navigation item, the listening ring, a live dot. A green label on a dark surface uses this value (9:1) or onSurface text, never #1B7A43.
- **primaryContainer** (#123B24) with **onPrimaryContainer** (#B9F0D0) - selected row, tinted chip, the user's own message bubble
- **secondary** (#8D969E) with **onSecondary** (#14181C), **secondaryContainer** (#252A2F) with **onSecondaryContainer** (#DCE2E7) - chrome, navigation, quiet buttons
- **tertiary** (#7E868D) with **onTertiary** (#121417), **tertiaryContainer** (#23272B) with **onTertiaryContainer** (#D3D9DF) - tertiary is the same grey as the second accent, so it is a neutral role only and must never become a second action colour
- **inverseSurface** (#F0F2F3) / **inverseOnSurface** (#17191B) / **inversePrimary** (#1C7C46) - snackbars and tooltips
- **error** (#E06C75) with **onError** (#24090B) - destructive actions and nothing else

**Light (derived, secondary):** primary #1C7C46 / onPrimary #FFFFFF / primaryContainer #C8EED8 / onPrimaryContainer #082414; secondary #555E66 / onSecondary #FFFFFF / secondaryContainer #E1E5E9 / onSecondaryContainer #181C20; tertiary #6B737A / onTertiary #FFFFFF / tertiaryContainer #E6EAEE / onTertiaryContainer #1B2024; surface #F4F5F6 / onSurface #16181A / surfaceContainerLowest #FFFFFF / surfaceContainerLow #ECEEF0 / surfaceContainer #F4F5F6 / surfaceContainerHigh #E3E6E9 / surfaceContainerHighest #D8DDE1 / onSurfaceVariant #4A5158 / outline #6B737A / outlineVariant #C9CFD4; inverseSurface #1B1D1F / inverseOnSurface #F0F2F3 / inversePrimary #2ECC71; error #B8323B / onError #FFFFFF.

Rules: green is the only hue in the interface, split by job - #1B7A43 fills buttons, #2ECC71 marks live and active states, and neither becomes a second decorative accent. Tertiary is a neutral grey, never an action. Secondary grey is chrome and navigation. "One accent moment per screen" is a hierarchy rule: at most one element reads as the most important thing on the screen, and if two compete, one becomes outline or muted. No second hue anywhere - no blue, no gold, no orange, no purple, no neon, no gradient text.
## 3. Typography Rules
- **Arabic display and body:** Cairo - weights 400/600/700. Arabic line height 1.6, never letter-spaced.
- **Latin UI:** Outfit (400/500/600) - Inter is banned.
- **Wordmark:** the LEVELUP AI lockup is drawn artwork, so it is used as an image, not as type. Bungee applies only if any text is ever set in it - never set UI text in Bungee. Latin UI stays Outfit; Outfit heavy is the fallback if a text lockup is ever needed. Bungee has no Arabic glyphs, so it never carries Arabic text.
- **Numbers:** Latin digits in LTR isolate, or Arabic-Indic digits - one convention per screen, never mixed. Units follow the number in an isolate ("0 MB", not "MB 0").
- **Scale (sp):** 32 display / 22 title / 16 body / 14 label / 12 caption. Hierarchy comes from weight and color, not size jumps. The input placeholder is 16sp, never larger than assistant text.

## 4. Component Stylings
- **App bar:** 56dp, start-aligned back or close button 48dp at the leading edge (right in RTL), one centered lockup, no duplicate status.
- **Buttons:** primary filled green 40dp min height with 48dp touch target; secondary outline; text button for tertiary. Pressed state is a 1dp inward translate plus 8% surface darkening. No glow, no shadow beyond 8dp.
- **Chat bubbles:** inbound only on the leading side (left in RTL) in Surface Low, 20dp radius with a 4dp tail corner; no coloured border on bubbles. The user's own messages are the only green-filled surface.
- **Chips and suggestions:** 48dp tall, outline style, label 14sp, appear after the last reply, never above it.
- **Inputs:** 56dp field in Surface High with Hairline outline, label above when needed, focus ring in green.
- **Switches:** M3 52x32dp, outline visible, thumb neutral, track green only when on; an off state must be visible somewhere on every screen that shows switches.
- **Lists:** one surface, dividers only, no card-inside-card.
- **Loaders:** skeletal shimmer matching final dimensions. No circular spinners.
- **Empty states:** composed - an icon, one sentence, one action. Never a large black void.

## 5. Layout Principles
8dp grid; spacing values only 8/16/24/32. Every interactive target 48dp. Single column on mobile, no horizontal scroll. Navigation uses an M3 navigation bar 80dp with icons plus labels - never four bare text segments. Screens that sit over the game are bottom sheets with a drag handle. Nothing overlaps; every element owns its zone.

## 6. Motion & Interaction
Spring motion tuned smooth, not bouncy: stiffness 120, damping 26. No linear easing. Press-and-hold is one voice gesture, and a visible tap-to-lock toggle is always offered as its equal: press and hold the mic, the state changes visibly, release sends. Transitions animate transform and opacity only. The radar pulse is the one perpetual loop allowed.

## 7. Language & Audience
Ordinary people, not developers: plain words, no jargon, no English loanwords where an Arabic word exists. The principle "إرشاد فقط - أنت من يتحكم" / "Guidance only - you stay in control" holds in behaviour everywhere, but the visible line appears only on the guidance, voice and onboarding screens. No account, signup, login or pricing anywhere; the app opens straight into the chat. The app never claims to act on its own.

## 8. Anti-Patterns (Banned)
No emojis. No Inter. No pure black. No blue, no gold, no orange, no purple, no neon, no second hue of any kind - the interface is graphite neutrals plus one green. No green used decoratively: if the green is not marking an action or a live state, it does not belong on the screen. No green on more than one competing element. No outer glows. No gradient text. No arrows of any kind - markers are circles, frames and focus dots. No 3-column equal card rows. No card-inside-card stacking. No invented metrics or fake statistics. No filler copy. No duplicate statements of the same state. No accent on icons that outrank their labels. No English-only screens: both languages must hold.

## 9. Voice Mode (first-class)
Voice is a mode, not an icon next to send. The mic is never the same size or weight as the send button.
- **Entry:** the composer carries one large voice control (64dp) that opens a full-height Voice Mode sheet with a drag handle; text remains available but secondary.
- **States:** Idle - outline ring, label "اضغط للتحدث" / "Tap to talk". Listening - green ring with a slow pulse, live waveform bars, elapsed timer, label "بيسمعك..." / "Listening...". Thinking - three-bar skeletal shimmer and "بيفكر..." / "Thinking...". Speaking - waveform plus "بيتكلم..." / "Speaking..." and a 48dp stop control. Error - inline message with a retry action. Only one state on screen at a time, and the state is stated once, never repeated in two places.
- **Gesture:** press-and-hold for a short command, and always keep a visible tap-to-lock toggle as an equal alternative so long sessions never tire the hand; while locked, a persistent indicator shows the mic is on, and a single tap ends it.
- **Interrupt:** interrupting is always one tap - the 48dp stop control during speaking, or a tap anywhere on the voice surface. Interrupting returns to Idle immediately.
- **Transcript:** every voice turn appends a transcript row: speaker label, the recognized text, a timestamp, and two quiet actions (إعادة / نسخ). The text is editable before it is sent, so a misheard word never goes out.
- **Behavior:** the voice surface follows the same one-accent rule; while listening, the waveform is the only green on screen. Voice responses keep the line "إرشاد فقط - أنت من يتحكم" and never claim the app acted on its own.
- **Motion:** waveform and ring animate transform and opacity only; state changes use the 200ms spring (stiffness 120, damping 26). No spinners.
