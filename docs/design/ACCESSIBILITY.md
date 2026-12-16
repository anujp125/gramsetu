# Accessibility Checklist

## Interaction and visual design
- Keep interactive targets at least 48 dp; provide a visible focus state and a logical TalkBack focus order.
- Give controls meaningful labels and state descriptions. Decorative icons should not create duplicate announcements.
- Meet at least 4.5:1 contrast for normal text. Never communicate status using colour alone; pair colour with text or an icon.
- Support system font scaling to 200% without clipped, overlapped, or unreachable content.
- Use plain language, familiar icons, constrained choices for critical inputs, and avoid requiring typing where a safe alternative exists.

## Language and audio
- Localize every user-facing label, error, date, and number format for each supported language; verify scripts do not clip or fall back to unreadable fonts.
- Offer audio read-aloud for notices and key guidance, with an adjustable speech rate where supported. Audio must supplement, not replace, readable text and visual controls.
- Make microphone use and recording state clear; provide an accessible way to stop or cancel.

## Verification
- Add automated UI checks for touch-target size, Hindi/English rendering, and large-font layouts.
- Manually review TalkBack labels, focus order, contrast, and audio controls on representative screens and devices.
- Test key tasks with first-time and low-literacy users using synthetic data; record task completion and errors without collecting personal data.
- Follow the [Test Strategy](../testing/TEST_STRATEGY.md) and [Usability Study Protocol](../testing/USABILITY_STUDY_PROTOCOL.md). Automated checks do not replace user testing.
