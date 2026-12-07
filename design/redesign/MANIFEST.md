# Redesign captures — LevelUp AI

Exports of the three redesign directions generated in Stitch project
`https://stitch.google.com/projects/17984765589295611909`.

- Every PNG is a full-resolution render of the Stitch screen document itself (the same 390x884
  document Stitch renders on its canvas), captured at 3x: **1170x2652 px**. They are exports, not
  canvas crops or screenshots of the Stitch editor.
- One folder per direction, one file per mode: `chat.png`, `radar.png`, `voice.png`.
- All screens are Arabic RTL, dark theme, flat placeholder game surface (no game art), so the
  layout is judged on its own structure.
- `IMPLEMENTATION-MAP-AND-TEST-PLAN.md` in this folder is the direction-agnostic half of the brief's
  pre-code deliverables (items 7 and 8). Its direction-specific half waits on the pick.

## Directions

### `a-coach-strip/` — guidance lives in a strip at the bottom of the live game view
One band carries the current instruction and its two actions; everything else stays out of the way.
Recommended base system.

| file | Stitch screen |
| --- | --- |
| `chat.png` | LevelUp AI — Main Chat (Redesign) |
| `radar.png` | LevelUp AI — Radar Live Guidance (Coach Strip) |
| `voice.png` | LevelUp AI — Voice Mode (Coach Strip) |

### `b-dock/` — a dock at the bottom holds the live window, the answer and the controls
More information on screen at once; the game is a bounded window, not the background.

| file | Stitch screen |
| --- | --- |
| `chat.png` | LevelUp AI — Main Chat (Stream Dock) |
| `radar.png` | LevelUp AI — Radar Live Guidance (Dock System) |
| `voice.png` | LevelUp AI — Voice Mode (Dock System) |

### `c-single-target/` — one object on screen: the target, the compass, or the voice state
Nothing to read except the one thing that matters right now.

| file | Stitch screen |
| --- | --- |
| `chat.png` | LevelUp AI — Main Screen (Voice-First) |
| `radar.png` | LevelUp AI — Radar Live Guidance (Compass Target) |
| `voice.png` | LevelUp AI — Voice Mode (Compass Target) |

## Voice states — `voice-states/`

The five voice states in the recommended coach-strip system, one Stitch screen each, same export
size as above. `board.png` is all five side by side (2110x952) with the state names under each.

| file | state | Stitch screen |
| --- | --- | --- |
| `board.png` | all five | — |
| `idle.png` | Idle | LevelUp AI — Voice Mode (Coach Strip Idle) |
| `listening.png` | Listening | LevelUp AI — Voice Mode (Coach Strip) |
| `thinking.png` | Thinking | LevelUp AI — Voice Mode (Coach Strip Thinking) |
| `speaking.png` | Speaking | LevelUp AI — Voice Mode (Coach Strip Speaking) |
| `error.png` | Error | LevelUp AI — Voice Mode (Coach Strip Error) |

Only the strip's contents change between states: idle has the mic and the hold-to-talk hint and no
green, thinking shows the question echo, the three dots, the progress line and a cancel action,
speaking shows the spoken answer with a grey waveform and stop/replay, error shows the mic-off glyph
with a retry button and a type-instead action.

## Mode family — `modes/`

The three display modes rebuilt in the same coach-strip system, so a mode change is a change of
container, not of design language. `board.png` shows all three side by side (1266x952).

| file | mode | Stitch screen |
| --- | --- | --- |
| `board.png` | all three | — |
| `floating-window.png` | Floating window | LevelUp AI — Floating Window (Coach Strip) |
| `side-panel.png` | Side panel | LevelUp AI — Side Panel (Coach Strip) |
| `bottom-sheet.png` | Bottom sheet | LevelUp AI — Bottom Sheet (Coach Strip) |

## Supporting screens — `supporting/`

| file | screen | Stitch screen |
| --- | --- | --- |
| `board.png` | all three | — |
| `session-log.png` | Session log | LevelUp AI — Session Log (Coach Strip) |
| `settings.png` | Settings | LevelUp AI — Settings (Coach Strip) |
| `markers.png` | Markers preview | LevelUp AI — Markers Preview (Coach Strip) |

## Defects visible in these captures

These are in the generated screens themselves, not in the export:

- `a-coach-strip/radar.png`: the marker rail on the right is clipped by the frame edge, and its
  rotated labels (`1 دقيقة`, `2 دقيقة`, `3 دقيقة`) are cut.
- `b-dock/radar.png`: the two dock cards sit flush on the bottom edge with no safe-area inset; the
  guidance text wraps to four lines in a narrow card and `المدى` reads as an empty value.
- `b-dock/voice.png`: the `الالتقاط متوقف` chip is pinned to the top edge with no inset.
- `a-coach-strip/voice.png` and `b-dock/voice.png`: the strip/dock controls sit on the very bottom
  edge, so a device gesture bar would overlap them.
- `a-coach-strip/chat.png`: the previous turn's suggestion text is rendered at very low contrast.
- `c-single-target/voice.png`: a large empty band (about 200 px) opens between the instruction and
  the compass, and the placeholder game label sits near the top instead of centred in the game area.
- `modes/side-panel.png`: the composer overlaps the third card and the panel's bottom edge runs past
  the frame, so the conversation has no room to grow.
- `modes/bottom-sheet.png`: the sheet's bottom edge is cut by the frame and a large empty band opens
  between the header and the first message.
- `modes/floating-window.png`: the top bar has almost no inset, so the wordmark and close control sit
  on the frame edge.
- `voice-states/`: the strip's internal spacing is not identical across the five states (thinking
  and speaking carry more empty space than idle), and the placeholder game label sits at a
  different height on each screen. A real implementation fixes both in one component.
- `supporting/settings.png`: the group blocks run past the frame's right edge, so every row's fill
  and divider are clipped.
- `supporting/session-log.png`: a large empty band opens under the fourth entry before the bottom
  actions.

## Not in this folder

- The direction-specific half of the implementation map and test plan (placement, geometry, text
  truncation priority, type ramp per direction) is not written: it needs the pick of A, B or C.
- Nothing here has been registered as the app's design system; the token changes are still a
  proposal awaiting approval.
