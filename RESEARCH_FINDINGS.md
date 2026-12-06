# Research Findings for "8" Trading Journal

## 1. Glassmorphism Library Comparison

### Options Evaluated

| Criteria | Mochi Compose 0.3.0 | PrismalAGSL | liquid-glass 0.2.3 |
|----------|---------------------|-------------|---------------------|
| **Maven Central** | ✅ `io.github.feice11:mochi-compose:0.3.0` | ❌ Not on Maven Central | ✅ `io.github.nadeemiqbal:liquid-glass:0.2.3` |
| **API Stability** | Stable, Material3 independent | Experimental, AGSL-focused | Beta, Modifier-based |
| **Compose Compatibility** | Excellent (Compose BOM aligned) | Good (requires AGSL) | Good |
| **Fallback (API<33)** | Manual implementation needed | Automatic (frost/blur) | **Auto-tiered, memory-friendly** |
| **Memory Profile** | Standard | Standard | **Optimized (no offscreen buffer on low-mem)** |
| **Components** | MochiSurface, MochiCard | LiquidGlassSurface | GlassCard, GlassNavBar, Modifier.liquidGlass() |
| **Documentation** | Good (GitHub + samples) | Limited | Good (README + samples) |
| **Last Update** | 2024 | 2023 | 2024 |
| **G2 Continuous Corners** | ✅ Native support | ❌ | ❌ |
| **AGSL Liquid Glass** | ✅ Built-in | ✅ Core focus | ❌ (uses RenderEffect) |

### Recommendation: **Mochi Compose 0.3.0**

**Rationale:**
1. **Maven Central availability** - Critical for reliable CI/CD builds
2. **G2 continuous corners** - Native support for iOS-style rounded corners (requirement)
3. **Material3 independent** - No conflicts with our Material3 theme
4. **API stability** - 0.3.0 is production-ready with semantic versioning
5. **AGSL liquid glass built-in** - True backdrop blur, edge refraction, specular highlights on API 33+
6. **Fallback strategy** - We implement custom fallback using semi-transparent surfaces with borders (memory-safe, no offscreen buffer)

**Fallback Implementation:**
```kotlin
// API 33+: Mochi Compose with AGSL
// API <33: Custom GlassSurface with semi-transparent background + border
// Zero offscreen buffer allocation on any API level
```

---

## 2. Font Pair Evaluation

### Options Evaluated

| Criteria | Vazirmatn + Inter | Vazirmatn + Plus Jakarta Sans |
|----------|-------------------|-------------------------------|
| **Readability (12-14sp)** | Excellent (Inter optimized for UI) | Excellent (Plus Jakarta slightly wider) |
| **Visual Harmony with "8"** | ✅ Inter's geometric "8" matches glyph | Plus Jakarta's "8" more humanist |
| **Weights Available** | Regular, Medium, SemiBold, Bold | Regular, Medium, SemiBold, Bold |
| **Variable Font** | ✅ Yes (both) | ✅ Yes (both) |
| **Persian Digits** | ✅ Native in Vazirmatn | ✅ Native in Vazirmatn |
| **Latin + Symbols** | ✅ Full coverage in Inter | ✅ Full coverage |
| **File Size (TTF subset)** | ~180KB (3 weights each) | ~220KB (3 weights each) |
| **License** | OFL (both) | OFL (both) |
| **Fallback Behavior** | System Roboto/Noto | System Roboto/Noto |

### Recommendation: **Vazirmatn (Persian) + Inter (Latin)**

**Rationale:**
1. **Inter's "8" glyph** is geometric and monolinear - perfect visual match for our custom vector "8" logo
2. **Smaller file size** - Critical for APK size
3. **Industry standard** - Inter is the de facto UI font (GitHub, Figma, Vercel, etc.)
4. **Better hinting at small sizes** - Inter designed specifically for UI at 11-14px
5. **Variable font support** - Future-proof for dynamic weight adjustments

---

## 3. RTL/LTR Implementation Patterns

### Key Findings

**LayoutDirection Handling:**
```kotlin
// Automatic via CompositionLocalProvider
CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) { ... }

// Or use string resources with auto-mirroring
// Compose automatically mirrors: Icons, Navigation, Text alignment
```

**Number Formatting:**
```kotlin
// Persian locale → Persian-Indic digits (۰۱۲۳۴۵۶۷۸۹)
// English locale → Western digits (0123456789)
// Use Locale-aware formatters:
NumberFormat.getNumberInstance(locale).format(number)
```

**Date Formatting:**
```kotlin
// Persian locale → Jalali calendar (via kotlinx-datetime + custom)
// English locale → Gregorian
// Use DateTimeFormatter.withLocale(locale)
```

**Icon Mirroring:**
- Navigation icons (back arrow, drawer) auto-mirror in RTL
- Custom directional icons (charts, trends) should NOT mirror
- Use `autoMirrored="false"` in XML or `ImageVector` with manual handling

**Dynamic Locale Change:**
```kotlin
// Without restart (API 24+):
val config = resources.configuration.apply {
    setLocale(newLocale)
    setLayoutDirection(newLocale)
}
resources.updateConfiguration(config, resources.displayMetrics)
// Requires Activity recreation for full effect
```

---

## 4. Trader Journal Requirements Analysis

### Qualitative Fields Actually Used

| Field | Type | Why Critical |
|-------|------|--------------|
| **Setup Type** | Tag/Category | Pattern recognition, strategy validation |
| **Entry Reason** | One sentence | Prevents hindsight bias, forces thesis |
| **Exit Reason** | One sentence | Distinguishes plan vs emotion exits |
| **Rule Adherence (1-5)** | Score | Quantifies discipline, correlates with P&L |
| **Pre-Trade Mental (1-5)** | Score | Psychology mirror correlation |
| **Post-Trade Mental (1-5)** | Score | Detects tilt, revenge trading |
| **Session** | Enum (London/NY/Asian) | Session-based performance analysis |
| **R-Multiple** | Calculated | Risk-normalized performance |
| **Screenshot** | Image | Visual context for review |

### Common Failure Modes & Design Requirements

| Failure Mode | Cause | Design Requirement |
|--------------|-------|-------------------|
| **Delayed logging** | Friction, forgetfulness | **Quick 3-min entry** (5 fields), push notification reminder |
| **Hindsight bias** | Memory reconstruction | **Entry reason locked at entry**, immutable timestamp |
| **Deleting losers** | Ego protection | **No delete without confirmation**, archive instead, "ghost trades" view |
| **No review loop** | No scheduled time | **Weekly review prompt**, equity curve visible on home |
| **Over-trading** | No friction | **Rule adherence checklist** before save, session limits |
| **Revenge trading** | Emotional state | **Pre/post mental state tracking**, psychology mirror chart |

---

## 5. Dark Theme Glassmorphism

### Key Insight
**Dark glass ≠ Black glass.**

| Surface | Light Theme | Dark Theme |
|---------|-------------|------------|
| Background | `#F5F5F7` | `#0E0E10` (deep blue-black) |
| Glass Surface | `#80E5E5EA` (128 alpha) | `#802C2C2E` (128 alpha) |
| Glass Border | `#40000000` | `#40FFFFFF` |
| Primary | `#C0C0C0` (Silver) | `#E0E0E8` (Metallic Silver) |
| Contrast Ratio | 4.5:1+ | 4.5:1+ |

**Implementation:**
- Same alpha values (50% surface, 25% border)
- Inverted border color (dark on light, light on dark)
- Silver primary preserved in both themes
- Profit/Loss colors brightened for dark (WCAG AA)

---

## 6. Branding "8" - Glyph Design

### Vector Approach
- **NOT a font glyph** - Custom SVG/VectorDrawable
- **Geometric construction** - Two perfect circles with continuous curvature (G2)
- **Metallic silver gradient** - `#C0C0C0` → `#E8E8E8` with specular highlight
- **Adaptive icon layers:**
  - Foreground: Glyph vector (silver)
  - Background: Gradient (light) / Dark gradient (dark)
  - Monochrome: Single-color for Android 13+ themed icons

### Splash Animation
1. Scale 0 → 1 with spring (damping 0.6)
2. Rotation 360° with cubic easing
3. Shimmer sweep (gradient mask)
4. Fade-in app name + tagline
5. Total: 2 seconds → navigate to Home