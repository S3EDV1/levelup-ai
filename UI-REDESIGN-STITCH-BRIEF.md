# LevelUp AI — UI Audit and Google Stitch Redesign Brief

> **Audience:** the coding/design agent working in this repository.
> **Primary objective:** critically audit the existing Android UI, use Google Stitch as the primary design exploration tool, and produce a materially better, coherent mobile UI system before changing production Compose screens.
> **Repository:** `S3EDV1/levelup-ai`
> **Working branch:** `implementation` (do not work directly on `main`).
> **Platform:** native Android, Kotlin + Jetpack Compose. Stitch is the design tool, not the runtime UI framework.

## 0. Critical reset: the current UI is not acceptable

**This is a corrective redesign, not a routine polish pass.** The user has explicitly reported that the current UI has become badly broken and is not meeting the intended quality. Treat that feedback as a serious release-blocking design problem. Do not defend the current result, minimize the complaint, or assume the previous design direction is worth preserving.

Your job is to find out exactly what is wrong, show evidence, and produce a visibly stronger replacement.

### Non-negotiable instructions

1. **Do not patch around a fundamentally weak design.** If hierarchy, layout, spacing, typography, screen composition, or interaction flow is wrong, redesign the affected screen from the structure up.
2. **Do not mistake activity for progress.** Changing colors, adding shadows, rounding cards, swapping icons, or rearranging a few buttons is not a redesign if the underlying screen still looks confusing, generic, crowded, or unusable.
3. **Do not blindly preserve the current screenshots or DESIGN.md.** They are evidence and starting references, not proof of quality. Keep only what survives critical review.
4. **Inspect the actual app, not just the design brief.** Run the app or inspect the available runtime screenshots. Compare every important screen against the intended gameplay context. If you cannot run it, say exactly what you inspected and what remains unverified.
5. **Show the failures plainly.** For each major screen, document the specific visual/UX defects, why they matter during gameplay, and the proposed correction. Use annotated or side-by-side screenshots where possible.
6. **Use Google Stitch as the main design exploration tool.** Actually use the available official Stitch skills and connected MCP. Do not claim Stitch was used unless real project/screens and generated outputs can be shown.
7. **Explore genuinely different solutions.** Do not submit three near-identical variations. Change the composition and interaction hierarchy where needed, then compare them against the same usability criteria.
8. **Do not start Compose implementation before review approval.** First deliver the audit, Stitch alternatives, recommendation, and implementation map. Wait for the user's explicit approval of the chosen direction.
9. **Do not hide behind limitations.** If Stitch is unavailable, report the exact blocker and stop claiming design work was completed. You may still complete the repository audit and explain what setup is needed.
10. **Be accountable and precise.** Never say "fixed", "redesigned", "polished", or "tested" without a verifiable artifact or test result.

### Definition of an acceptable redesign

The redesign is acceptable only when:
- the core screens look clearly and materially better than the current implementation, not merely different;
- the visual hierarchy is obvious within a quick glance;
- controls and text remain readable while a game is visible;
- Arabic RTL and English LTR both work intentionally, including mixed-language content;
- Chat, Radar, Voice, and the three overlay modes feel like one product;
- every shown control has a defined behavior and every unavailable capability is labeled honestly;
- screenshots demonstrate the result at realistic phone dimensions, not only enlarged presentation mockups.

If any of these conditions is not met, mark the work **NOT READY** and explain what remains. Do not lower the bar just to finish quickly.

**Required opening statement in your audit:**  
"The current UI has been reported as unacceptable. I will not defend it or apply cosmetic patches. I will inspect the actual implementation, identify the root causes, and present a materially different, evidence-backed redesign for approval before changing production Compose code."

---

## 1. What success means

Deliver a UI that looks and feels like a polished, credible game companion rather than a collection of disconnected mock screens. It must be:
- unmistakably designed for use while a game remains visible;
- fast to understand at a glance, low-distraction, readable at phone size;
- coherent across chat, voice, screen-reading guidance, and all four presentation modes;
- excellent in Arabic RTL and valid in English LTR, with the other planned languages considered without breaking layout;
- accessible, touch-friendly, and honest about what is live versus placeholder;
- implementable in the existing native Compose project without importing Stitch-generated web code.

Do not optimize for a flashy portfolio screenshot at the expense of real gameplay usability.

## 2. Start with a fresh, evidence-based repository audit

Before proposing a redesign:
1. Confirm the current branch and HEAD commit. Work only on `implementation`.
2. Read `README.md`, `SETUP.md`, and `DESIGN.md`, then inspect the actual Kotlin source, resources, navigation, tests, and committed visual assets.
3. Inspect **both**:
   - `design/` — the original design references;
   - `screens/` and `app/src/test/snapshots/images/` — current captures/renders, where present.
4. Enumerate every real route and screen from `Routes.kt` and the navigation graph. The documentation mentions ten designed screens and an eleventh Voice Mode route; verify the actual code rather than assuming the docs are current.
5. For every screen, record: purpose, primary action, secondary actions, important states, game visibility needs, navigation entry/exit, and whether the controls really work.
6. Check the actual implementation for RTL behavior, typography/fonts, spacing, contrast, touch target sizes, semantics/content descriptions, loading/empty/error states, long text, keyboard behavior, and small-screen clipping.
7. Check whether each apparent overlay is a real Android `WindowManager` overlay or only a screen/mockup. Do not describe a simulated surface as a working overlay.
8. Identify contradictions or stale claims across README, SETUP, DESIGN, screenshots, and code. Report them; do not silently treat documentation as truth.

**Important:** earlier reviews may have assigned provisional scores. Do not reuse a previous score as the new result. Re-score from current evidence and clearly distinguish source-code inspection from screenshot-based visual inspection.

## 3. Google Stitch is the primary UI design workflow

Use the official Google Labs skills repository:
- https://github.com/google-labs-code/stitch-skills

First inspect its current README and the exact skill files. Use the compatible skills that are actually installed/available in your agent environment. Prioritize:
1. `stitch::enhance-prompt` — turn each screen brief into a precise, structured Stitch prompt.
2. `stitch::manage-design-system` — establish one project-level design system and apply it consistently.
3. `stitch::generate-design` — create new screens and explore alternatives.
4. `taste-design` — apply anti-generic design critique and improve visual quality.
5. `design-md` — document and maintain the semantic design system.
6. `upload-to-stitch` — upload existing screenshots/reference assets when needed.

Official skills source: https://github.com/google-labs-code/stitch-skills

### Stitch connection and security
- Verify that the Stitch MCP server is actually connected before claiming to have used Stitch. The expected server endpoint documented by the skills is `https://stitch.googleapis.com/mcp`.
- If it is not connected, do not fake a result, create imaginary screen IDs, or substitute a random generated image. Report the exact missing setup step and pause the Stitch-dependent work.
- Follow the official repository's current installation instructions; do not invent CLI flags or config paths.
- Keep API keys/OAuth credentials in user-level configuration or environment variables. Never put credentials in this repository, source code, screenshots, logs, commits, or prompts.
- Stay within free-tier access. Do not enable billing, buy credits, or use paid services. Verify current limits from official Stitch documentation rather than assuming a fixed quota.
- If the Stitch skill requires user confirmation before uploading/registering a design system, present the proposed name, palette, fonts, and corner-radius approach and wait for explicit approval.

### Correct way to use Stitch for this native Android app
- Use the existing screenshots as visual references, then create/refine **mobile** screens in Stitch.
- Treat Stitch HTML/code as a design artifact/reference only. The shipped app remains Kotlin + Jetpack Compose.
- Do not convert this project to React, React Native, Flutter, or a web app.
- Do not use `stitch::react-native` for implementation; it does not produce native Jetpack Compose code.
- Do not assume `code-to-design` can directly ingest Jetpack Compose. If considering it, first verify its current supported inputs; prefer screenshot/reference-image workflow for this project.
- Follow the current `generate-design` skill pipeline: inspect project and design system first, enhance the prompt before every generation/edit, generate, inspect the result, then refine targeted issues rather than regenerating everything.
- Save generated Stitch previews/assets in a clearly named, reviewable location such as `.stitch/designs/` only if the skill/tool supports it. Keep temporary generated files out of production source folders.

## 4. Existing product and design constraints

Read the full current `DESIGN.md`; it is the existing design baseline, not an unquestionable law. Preserve deliberate product requirements unless evidence shows a real usability problem and you explain the trade-off.

Known product intent:
- LevelUp AI is a game companion that gives guidance while the user remains in control. It must never imply that it plays the game autonomously.
- Main experiences include chat, voice, screen-reading/guidance, session log, settings, permissions, markers, and four presentation modes: Radar, Floating Window, Side Panel, Bottom Sheet.
- The app is Arabic-first. Arabic RTL and English LTR must both be first-class layouts, not merely a mirrored screenshot.
- Planned selectable UI languages are Arabic, English, Russian, Chinese, and Dutch. Verify current implementation status; do not claim localization is complete if it is not.
- The design baseline describes graphite neutrals with one green accent, Cairo for Arabic and Outfit for Latin UI, an 8dp spacing rhythm, clear hierarchy, and restrained motion. Validate actual contrast and readability; do not blindly preserve inaccessible color choices.
- The product is intended to be a personal game assistant, not a social network or account-based SaaS. Do not add signup/login, pricing, subscription upsells, fake leaderboards, social feeds, or unrelated dashboards.
- Do not invent performance metrics, player statistics, game detections, online status, or AI capabilities. Use explicit empty/loading/permission states where data is unavailable.

## 5. Required design exploration

Do not redesign every screen independently. Build a coherent system and shared components first.

### Priority A — core gameplay experience
Design and compare at least three genuinely different layout directions for:
1. **Main Chat / Composer:** readable conversation over a game, compact composer, clear distinction between text and voice actions, useful suggestions without clutter.
2. **Radar / Live Guidance:** unmistakable visual hierarchy, meaningful markers and focus area, clear explanation of what is detected versus merely illustrative, controls that do not cover critical game content.
3. **Voice Mode:** distinct Idle, Listening, Thinking, Speaking, and Error states; visible interrupt/stop action; transcript review/edit before sending; press-and-hold and tap-to-lock alternatives; no ambiguous microphone state.

For these screens, generate three alternatives where Stitch supports variants. Explain the meaningful differences and recommend one direction with reasons. Do not make three cosmetic copies.

### Priority B — presentation modes
Design a consistent family for:
4. Floating Window
5. Side Panel
6. Bottom Sheet

They must feel like three deliberate ways to expose the same assistant, not three unrelated apps. Show how each preserves game visibility, handles drag/resize/collapse/dismiss, and behaves in portrait and narrow layouts. Mark any behavior that requires Android implementation beyond the visual mockup.

### Priority C — supporting screens
Review and redesign as needed:
7. Read State & Privacy
8. Session Log
9. Settings and Gemini credential state
10. Markers Preview
11. First-run Permissions / onboarding

Do not spend equal effort on all screens. Fix the core interaction and visual language first, then align supporting screens.

## 6. Mandatory UX states and edge cases

For every relevant screen, explicitly design or document:
- first launch / no permission granted;
- permission denied, revoked, or unavailable;
- no screen capture active;
- no AI response yet / empty conversation;
- processing and network delay;
- microphone denied or unavailable;
- Listening, Thinking, Speaking, interruption, and recoverable error;
- long Arabic and English text, mixed Arabic/Latin terms, numbers, and timestamps;
- keyboard open and small-height devices;
- no Gemini credential / invalid credential / credential saved;
- user dismisses or switches overlay mode;
- accessibility font scaling and TalkBack focus order.

Never show a permanent spinner or an endless fake waveform. Every active state needs a clear exit or recovery action. Do not make a control look interactive unless its behavior is defined.

## 7. Visual quality rules — do and do not

### Do
- Make the game the visual context and the assistant the supporting layer.
- Use strong hierarchy, disciplined spacing, consistent component geometry, and a small number of meaningful actions.
- Keep text short and scannable during gameplay; reserve detailed explanations for expanded views.
- Design clear focus, pressed, disabled, selected, and error states.
- Use real app copy from the repository where possible. If copy must change, explain why and keep Arabic natural Egyptian/Modern Standard wording consistent with the product.
- Use icons consistently and pair unfamiliar icons with labels.
- Ensure the primary action is obvious without making every control bright or filled.
- Keep all touch targets usable and avoid controls too close to screen edges or Android system gestures.
- Check contrast against both the app surface and the variable game background.
- Keep the same design tokens and component rules across all modes.

### Do not
- Do not add decorative gradients, neon glows, random accent colors, glass effects that reduce legibility, or excessive blur.
- Do not add generic AI-dashboard cards, fake metrics, fake player stats, filler labels, or invented content.
- Do not use equal three-column card grids or card-inside-card nesting as a default layout.
- Do not use emoji as UI icons.
- Do not place several competing green primary actions on one screen.
- Do not obscure the game's important area with oversized panels or unnecessary controls.
- Do not shrink controls below practical touch sizes just to fit a screenshot.
- Do not rely on color alone to communicate state.
- Do not use English-only UI or assume RTL is solved by setting a global RTL flag.
- Do not add features outside the product scope just to make screens look fuller.
- Do not claim an overlay, capture, voice session, or model integration works because Stitch depicts it.

## 8. Evaluation rubric and scoring

Score the current UI first, then the proposed Stitch direction, each out of 10. Include evidence and at least one screenshot/source reference per major finding.

| Category | Weight |
|---|---:|
| Gameplay usability and low distraction | 20% |
| Visual hierarchy and polish | 15% |
| Arabic RTL and English LTR quality | 15% |
| Consistency and design system | 10% |
| Chat and composer usability | 10% |
| Voice states and controls | 10% |
| Overlay mode coherence and game visibility | 10% |
| Accessibility, contrast, and touch targets | 5% |
| Empty, loading, error, and permission states | 5% |

A high score must be earned with evidence. Do not inflate scores to be encouraging. List critical blockers separately; a polished static screen cannot compensate for missing or misleading behavior.

## 9. Deliverables before touching production UI code

Create a review package containing:
1. **Current-state audit:** score, evidence, screen-by-screen findings, critical defects, and stale documentation.
2. **Design direction proposal:** recommended visual direction, design principles, and trade-offs.
3. **Stitch project/screens:** real project and screen identifiers/links, if MCP is available; include the actual generated screenshots.
4. **Three core-screen alternatives:** Chat, Radar, Voice, with a short comparison and a clear recommendation.
5. **Mode family:** Floating Window, Side Panel, Bottom Sheet.
6. **Updated design-system proposal:** token changes and rationale, especially any deviation from the existing `DESIGN.md`.
7. **Implementation map:** exact Compose files/components to change, shared components to extract, and any behavior that needs Android platform work rather than UI styling.
8. **Test plan:** Paparazzi renders, screenshot review, RTL/LTR checks, accessibility checks, and the smallest relevant instrumentation coverage.

**Checkpoint:** do not edit or replace production Kotlin/Compose screens, navigation, dependencies, Gradle versions, or existing golden screenshots until the user has reviewed the Stitch options and explicitly approved the chosen direction. Design-only files and a review report are allowed. Do not update Paparazzi golden files merely to make tests pass.

## 10. Implementation rules after approval

Once the user approves a direction:
- Implement in small, reviewable steps on `implementation`; do not touch `main`.
- Reuse or improve existing Compose components instead of duplicating them.
- Keep UI state and behavior explicit. No no-op callbacks, fake controls, or decorative switches that do not change state.
- Keep visual work separate from platform integrations such as MediaProjection, WindowManager overlays, microphone/audio, and Gemini networking. Clearly mark any integration still missing.
- Preserve the pinned toolchain unless a verified compatibility issue requires a change.
- Run focused unit/theme/navigation tests and Paparazzi render/verify tasks. Inspect changed PNGs visually. Run emulator tests only where Android behavior is affected.
- Never overwrite screenshot baselines without inspecting and explaining every intended visual change.
- Report commands run, tests passed/failed, screenshots produced, and known limitations. Do not claim tests were run if they were not.

## 11. First response expected from the agent

Start by confirming:
- current branch and commit;
- whether Stitch MCP is connected;
- which official Stitch skills are installed and usable;
- which source files and screenshot folders were inspected.

Then provide a concise audit summary and proceed with the non-destructive Stitch design phase. If Stitch is unavailable, stop before claiming any Stitch work and give the exact connection requirement. Do not ask the user broad questions that can be answered by inspecting the repository. Ask only for decisions that genuinely require the user's preference or approval.
