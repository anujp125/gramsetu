# UI Guidelines
- **Language first:** first screen is language selection (icon + audio). All text from resources; fonts subsetted per language.
- **Icon-driven:** every primary action has an icon, a short label and an audio cue; avoid text-heavy screens.
- **Large targets and contrast:** minimum 48dp tap targets (prefer larger), high-contrast theme, support system font scaling.
- **Voice:** push-to-talk button with clear listening/processing states; transcript shown; **read-back confirmation** (audio + text) before submitting any request.
- **Sync states:** distinct badges: "Saved on Device (Waiting to Sync)", "Syncing", "Server Acknowledged", "Needs attention (retry)". Cached content shows "Updated <time>".
- **Shared devices:** profile switcher with avatars/names, PIN entry, neutral notification previews (no sensitive text), visible logout.
- **Assisted mode:** persistent banner indicating Sahayak session and beneficiary; consent step is explicit.
- **Errors:** plain-language, actionable, spoken aloud; never blame the user; always offer retry or "ask an official".
- **Performance budget:** lazy-load language/ML packs; avoid heavy animations; test on a 2 GB device.
- **Web admin:** dense but accessible tables, keyboard navigation, role-aware menus, clear audit trail.

## Android root design system
- `GramSetuTheme` is the shared source for Material 3 color, typography, shapes, spacing, elevation, and motion. Feature screens should use its tokens and reusable `core:ui` components rather than defining local variants.
- **Palette:** forest green `#145C43` is the primary action color; muted amber `#82501A` and slate blue `#315C7A` are supporting accents. Their containers are pale green `#E0F0E7`, warm neutral `#F6EBDD`, and soft blue `#E8EEF4`; use the matching `on*` colors from the theme. Text/container pairs are checked against the 4.5:1 contrast target.
- **Type:** use the bundled Noto Sans Devanagari subset for Hindi and Latin, with Material typography roles and system font scaling. Use 14–16sp body roles for essential copy; reserve 13sp `bodySmall` for supporting metadata. Keep labels short and do not truncate essential Hindi text.
- **Spacing and shape:** use the 2/4/8/12/16/24/32dp scale, 16dp screen margins, 12dp card padding and section gaps, and 112dp minimum dashboard tiles. Shapes use restrained 6–24dp corners.
- **Controls and tabs:** reusable cards, dashboard tiles, buttons, headers, and navigation live in `android/core/ui`. Keep interactive targets at least 48dp (primary actions 56dp). Bottom tabs show the selected text label; every icon retains its localized TalkBack description when its visual label is hidden.
- **Brand and icons:** use the shared GramSetu village-bridge mark and Material icons; keep decorative icons unlabeled and give standalone actions localized descriptions.
- **Motion:** use the shared short fades, restrained slide transitions, and press feedback. Respect system Reduce Motion; avoid looping or large-area movement except for an active voice state.
