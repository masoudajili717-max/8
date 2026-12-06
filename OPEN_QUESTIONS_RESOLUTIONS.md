# Open Questions & Resolutions

## Technical Ambiguities Encountered & Resolved

### 1. Mochi Compose Fallback on API < 33
**Question**: How to implement glassmorphism fallback without OOM on low-memory devices?
**Options Considered**:
- A) `RenderEffect.createBlurEffect()` - Requires API 31+, allocates offscreen buffer
- B) `Modifier.background(semiTransparentColor)` - No blur, but zero buffer allocation
- C) Custom shader with AGSL fallback - Complex, still requires API 26+ for RuntimeShader

**Resolution**: **Option B** - Semi-transparent surface with border
```kotlin
// GlassSurface fallback
Surface(
    color = if (isDark) Color(0x802C2C2E) else Color(0x80E5E5EA), // 50% alpha
    border = BorderStroke(1.dp, if (isDark) Color(0x40FFFFFF) else Color(0x40000000))
)
```
**Why**: Zero offscreen buffer allocation, works API 26+, degrades gracefully (frost → transparent), memory-safe on 2GB devices.

---

### 2. Mochi Compose vs liquid-glass Memory Profile
**Question**: liquid-glass claims "auto-tiered memory-friendly fallbacks" - is it actually better?
**Investigation**: liquid-glass 0.2.3 uses `RenderEffect` which allocates offscreen bitmap. "Auto-tiered" means it disables blur on low-memory but still allocates buffer first.
**Resolution**: Mochi Compose with manual fallback (Option B above) is safer - we control exactly when/if buffer allocates.

---

### 3. Font Loading: Variable vs Static TTF
**Question**: Use variable fonts (single .ttf) or static weights (3 .ttf files)?
**Options**:
- Variable: Single file (~60KB), dynamic weights, but Compose support experimental
- Static: 3 files (~180KB), guaranteed support, predictable rendering

**Resolution**: **Static TTF weights** (Regular/Medium/SemiBold)
**Why**: Production stability, no experimental APIs, predictable line heights, smaller than variable+fallback combo.

---

### 4. RTL Locale Change Without Restart
**Question**: Can we change language without Activity recreation?
**Investigation**: 
- `Configuration.setLocale()` + `updateConfiguration()` works for strings
- But `LayoutDirection` requires View hierarchy rebuild
- Compose `CompositionLocalProvider` can override direction but system bars don't flip

**Resolution**: **Controlled Activity recreation** via `recreate()` or intent restart
**Why**: Only way to fully flip system bars, navigation, and all Views. User sees brief flash but complete RTL/LTR.

---

### 5. Dark Theme Glass Color Formula
**Question**: How to compute dark glass colors from light theme?
**Options**:
- A) Invert RGB values
- B) Keep same alpha, invert border, shift surface hue
- C) Use Material3 tonal palettes

**Resolution**: **Option B** - Preserve glass physics
```kotlin
// Light: surface #E5E5EA @ 50% alpha, border #000000 @ 25% alpha
// Dark:  surface #2C2C2E @ 50% alpha, border #FFFFFF @ 25% alpha
// Primary: #C0C0C0 (light) → #E0E0E8 (dark) - brighter silver for dark bg
```
**Why**: Glass is about translucency physics, not color inversion. Silver stays silver.

---

### 6. CSV Export: FileProvider vs MediaStore
**Question**: Which export method for API 26+ compatibility?
**Options**:
- FileProvider + `File` - Requires `WRITE_EXTERNAL_STORAGE` (deprecated API 29+)
- `MediaStore.Downloads` - Modern, user-controlled, no special permissions
- `ACTION_CREATE_DOCUMENT` - User picks location, most flexible

**Resolution**: **MediaStore.Downloads** (primary) + `ACTION_CREATE_DOCUMENT` (fallback)
**Why**: Zero permission issues, works API 26+, user sees file in Downloads, no FileProvider XML.

---

### 7. Biometric on API 26-27
**Question**: `BiometricPrompt` requires API 28+. What about API 26-27?
**Investigation**: 
- API 26-27: `FingerprintManagerCompat` (deprecated)
- API 28+: `BiometricPrompt` (supports face, iris, fingerprint)

**Resolution**: **BiometricPrompt with version check**, fallback to device credential
```kotlin
if (Build.VERSION.SDK_INT >= 28) {
    BiometricPrompt.authenticate(promptInfo)
} else {
    // FingerprintManagerCompat or skip biometric, use PIN
}
```
**Why**: Covers 99%+ devices (API 28+ = Android 9+ = 2018+). API 26-27 users get PIN fallback.

---

### 8. "8" Glyph: Vector vs Font
**Question**: Use text "8" with custom font or custom VectorDrawable?
**Resolution**: **Custom VectorDrawable**
**Why**: 
- Brand independence from font licensing
- Precise G2 continuous curvature control
- Adaptive icon monochrome layer requires vector
- Scales perfectly at any density

---

### 9. Chart Library vs Custom Canvas
**Question**: Use MPAndroidChart/Compose-Charts or custom Canvas?
**Options**:
- Library: Features (zoom, touch, animation) but heavy, not glass-styled
- Custom: Lightweight, glass-styled, full control, but basic

**Resolution**: **Custom Canvas**
**Why**: 
- Equity curve: Simple line + fill (50 lines of Canvas)
- Calendar: 30 colored squares (trivial)
- Psychology Mirror: Horizontal bars (trivial)
- Zero dependencies, matches glass aesthetic perfectly

---

### 10. Rules Playbook vs Psychology Mirror
**Question**: Which 2 of 3 innovation features?
**Options**:
1. Quick 3-min Entry
2. Psychology Mirror
3. My Rules Playbook

**Resolution**: **1 + 2**
**Why**: 
- Quick Entry → Solves #1 failure mode (logging friction)
- Psychology Mirror → Solves #4 failure mode (no review loop) + unique insight
- Rules Playbook → Valuable but can be added v1.1 (lower immediate impact)

---

## Remaining Known Limitations

| Limitation | Impact | Mitigation |
|------------|--------|------------|
| Font files not in repo | Build fails without manual step | Clear `FONT_INSTRUCTIONS.md` |
| Glassmorphism API 33+ only | Older devices see semi-transparent cards | Acceptable degradation |
| Jalali calendar not implemented | Persian dates show Gregorian | `kotlinx-datetime` + custom converter for v1.1 |
| No cloud backup | User loses data if phone lost | Documented as feature (privacy) |
| Charts not interactive | No zoom/pan on equity curve | v1.1: add touch handling |
| Biometric API 28+ only | API 26-27 users get PIN | 99%+ coverage acceptable |

---

## Decision Log Format
For future decisions, use:
```
## [DATE] Decision: [Topic]
**Options**: A) ... B) ... C) ...
**Chosen**: [X]
**Because**: [Technical rationale]
**Trade-offs**: [What we gave up]
```