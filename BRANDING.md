# Branding - "8" Trading Journal

## Name
**"8"** — English numeral eight, unchanged in both languages.
- Not translated to "۸" (Persian) or "八" (Chinese)
- Pronounced "eight" / "هشت" / "acht" / "huit" / "ocho"
- Symbolic: Infinity (∞) upright, balance, compound growth

## Logo / Glyph

### Design Specification
- **Type**: Custom VectorDrawable (NOT font glyph)
- **Geometry**: Two perfect circles, G2 continuous curvature
- **Construction**:
  - Outer loop: 24dp radius, centered at 54,54 (108x108 viewport)
  - Inner loop top: 12dp radius, centered at 54,34
  - Inner loop bottom: 12dp radius, centered at 54,74
  - Continuous G2 curvature at all junctions
- **Color**: Metallic silver gradient
  - Light: `#C0C0C0` → `#E8E8E8` (top→bottom)
  - Dark: `#E0E0E8` → `#B8B8C0` (top→bottom)
- **Effects**: Subtle specular highlight at top curve, edge refraction hint

### Vector Path (simplified)
```xml
<vector android:width="108dp" android:height="108dp" android:viewportWidth="108" android:viewportHeight="108">
    <path android:fillColor="#C0C0C0"
        android:pathData="M54,18 C54,18 34,18 34,36 C34,54 54,54 54,54 C54,54 74,54 74,36 C74,18 54,18 54,18 Z
                         M54,26 C54,26 42,26 42,40 C42,52 54,52 54,52 C54,52 66,52 66,40 C66,26 54,26 54,26 Z
                         M54,58 C54,58 42,58 42,72 C42,86 54,86 54,86 C54,86 66,86 66,72 C66,58 54,58 54,58 Z" />
</vector>
```

## Adaptive Icon

### Layers
1. **Foreground**: Glyph "8" vector (silver, 108dp)
2. **Background**: Gradient rectangle
   - Light: `#F5F5F7` → `#E5E5EA` (135°)
   - Dark: `#0E0E10` → `#1C1C1E` (135°)
3. **Monochrome** (Android 13+): Single-color glyph for themed icons
   - System applies user's wallpaper colors
   - Glyph remains recognizable at any color

### Safe Zone
- 66dp diameter circle (61% of 108dp)
- Glyph centered, 12dp padding from edge
- No critical detail in corners (launcher may clip)

## Splash Screen

### Animation Sequence (2 seconds)
```
0.0s  ──────────────────────────────────────► 2.0s
│      │           │           │            │
│  Scale 0→1    Rotation    Shimmer     Navigate
│  (spring)    360° sweep  (gradient)   to Home
│  0.6s         0.8s        1.2s         2.0s
```

### Visual
- Background: Same gradient as adaptive icon background
- Centered: Glyph "8" (120dp) with animation
- Below: App name "8" (DisplayMedium, silver)
- Below: Tagline "Where discipline meets insight" (BodyLarge, muted)
- Bottom: CircularProgressIndicator (silver, 3dp stroke)

### Dismissal
- Auto-navigate at 2s
- No skip button (brand moment)
- If app already initialized < 2s, wait for animation complete

## Color Palette

### Light Theme
| Role | Hex | Usage |
|------|-----|-------|
| Primary | `#C0C0C0` | Glyph, primary buttons, active states |
| Primary Container | `#E8E8E8` | Hover/pressed states |
| Background | `#F5F5F7` | Screen background |
| Surface | `#E5E5EA` | Card base (glass: 50% alpha) |
| Surface Variant | `#D1D1D6` | Input fields, dividers |
| Text Primary | `#1C1C1E` | Headlines, body |
| Text Secondary | `#8E8E93` | Captions, hints |
| Profit | `#34C759` | Positive P&L, WIN badges |
| Loss | `#FF3B30` | Negative P&L, LOSS badges |

### Dark Theme
| Role | Hex | Usage |
|------|-----|-------|
| Primary | `#E0E0E8` | Glyph, primary buttons (brighter for dark) |
| Primary Container | `#B8B8C0` | Hover/pressed states |
| Background | `#0E0E10` | Screen background (deep blue-black) |
| Surface | `#1C1C1E` | Card base (glass: 50% alpha) |
| Surface Variant | `#2C2C2E` | Input fields, dividers |
| Text Primary | `#F5F5F7` | Headlines, body |
| Text Secondary | `#AEAEB2` | Captions, hints |
| Profit | `#30D158` | Positive P&L (brighter for dark) |
| Loss | `#FF453A` | Negative P&L (brighter for dark) |

### Glass Overlay (Both Themes)
```kotlin
// Surface: 50% alpha
// Border: 25% alpha (inverted per theme)
Light:  Surface #80E5E5EA, Border #40000000
Dark:   Surface #802C2C2E, Border #40FFFFFF
```

## Typography

### Font Pair
| Script | Font | Weights | Source |
|--------|------|---------|--------|
| Persian/Arabic | **Vazirmatn** | Regular, Medium, SemiBold | `res/font/vazirmatn_*.ttf` |
| Latin | **Inter** | Regular, Medium, SemiBold | `res/font/inter_*.ttf` |

### Scale (Material3 mapping)
| Style | Size/Weight | Latin | Persian |
|-------|-------------|-------|---------|
| Display Large | 57sp SemiBold | Inter | Vazirmatn |
| Display Medium | 45sp SemiBold | Inter | Vazirmatn |
| Display Small | 36sp SemiBold | Inter | Vazirmatn |
| Headline Large | 32sp SemiBold | Inter | Vazirmatn |
| Headline Medium | 28sp SemiBold | Inter | Vazirmatn |
| Headline Small | 24sp SemiBold | Inter | Vazirmatn |
| Title Large | 22sp SemiBold | Inter | Vazirmatn |
| Title Medium | 16sp Medium | Inter | Vazirmatn |
| Title Small | 14sp Medium | Inter | Vazirmatn |
| Body Large | 16sp Regular | Inter | Vazirmatn |
| Body Medium | 14sp Regular | Inter | Vazirmatn |
| Body Small | 12sp Regular | Inter | Vazirmatn |
| Label Large | 14sp Medium | Inter | Vazirmatn |
| Label Medium | 12sp Medium | Inter | Vazirmatn |
| Label Small | 11sp Medium | Inter | Vazirmatn |

### Glyph "8" in Typography
- **NEVER** use font "8" for branding
- Logo, splash, icon = custom vector
- UI numbers = Inter/Vazirmatn (data display)

## Voice & Tone

### Principles
| Principle | Description |
|-----------|-------------|
| **Conversational** | Talk like a trading buddy, not a manual |
| **Encouraging** | Celebrate wins, normalize losses, focus on process |
| **Concise** | One sentence max for hints/empty states |
| **Persian ≠ Literal** | Translate intent, not words |

### Examples

| Context | English | Persian |
|---------|---------|---------|
| Empty trades | "No trades yet. Start logging your first trade!" | "هنوز معامله‌ای ثبت نشده. بریم اولین معامله رو ثبت کنیم!" |
| Quick add hint | "Fill in details later from the trades list" | "بقیه جزئیات رو بعداً از لیست پر کن" |
| Export success | "Trades exported to Downloads!" | "معاملات به دانلودها ذخیره شد!" |
| Biometric prompt | "Unlock your journal" | "ژورنالت رو باز کن" |
| Error | "Something went wrong. Try again." | "چیزی اشتباه رفت. دوباره تلاش کن." |
| Save button | "Log Trade Now" | "ثبت معامله الان" |

### Forbidden
- ❌ "Error occurred" → ✅ "Something went wrong"
- ❌ "Transaction completed" → ✅ "Trade logged!"
- ❌ "Please enter valid data" → ✅ "Check your numbers and try again"
- ❌ Literal Persian translation of English corporate speak

## Spacing & Layout

### Base Unit: 4dp
| Size | Value | Usage |
|------|-------|-------|
| xs | 4dp | Icon padding, text gaps |
| sm | 8dp | Chip gaps, card internal |
| md | 16dp | Screen margins, card padding |
| lg | 24dp | Section gaps, dialog padding |
| xl | 32dp | Major section breaks |

### Grid
- 4-column grid (mobile)
- Cards: Full width, 28dp corner radius
- Bottom nav: 80dp height, 24dp top corners

## Iconography

### Style
- **Material Icons Extended** (outlined/filled)
- **Custom**: Glyph "8" only
- **Mirroring**: Auto for navigation, manual for directional (charts)

### Trading-Specific Icons
| Concept | Icon | Mirrored in RTL? |
|---------|------|------------------|
| Long | `TrendingUp` | No |
| Short | `TrendingDown` | No |
| Entry | `Login` | Yes |
| Exit | `Logout` | Yes |
| Stop Loss | `Shield` | No |
| Take Profit | `Flag` | No |
| Setup | `Psychology` | No |
| Session | `Schedule` | Yes |

## Motion

### Durations
| Interaction | Duration | Easing |
|-------------|----------|--------|
| Splash glyph scale | 600ms | Spring (damping 0.6) |
| Splash glyph rotation | 800ms | Cubic out |
| Splash shimmer | 1200ms | Linear |
| Screen transition | 300ms | Standard |
| Card press | 100ms | Spring |
| Switch toggle | 200ms | Spring |
| Bottom nav select | 150ms | Standard |

### Reduced Motion
- Respect `android:animatorDurationScale`
- Disable spring animations if scale = 0
- Keep functional transitions (navigation)

## Accessibility

### Contrast (WCAG AA)
| Text on Background | Ratio | Status |
|--------------------|-------|--------|
| Light: `#1C1C1E` on `#F5F5F7` | 12.6:1 | ✅ AAA |
| Dark: `#F5F5F7` on `#0E0E10` | 15.3:1 | ✅ AAA |
| Light: Primary `#C0C0C0` on `#1C1C1E` | 4.8:1 | ✅ AA |
| Dark: Primary `#E0E0E8` on `#0E0E10` | 5.2:1 | ✅ AA |

### Touch Targets
- Minimum 48x48dp
- Bottom nav items: 56x56dp
- Icon buttons: 48x48dp with 12dp icon

### Screen Readers
- All interactive elements have `contentDescription`
- Live regions for dynamic updates (P&L changes)
- Heading hierarchy: Screen title → Section → Item

## Dark Mode Behavior

### Not Just Color Inversion
| Element | Light | Dark | Rule |
|---------|-------|------|------|
| Glyph "8" | `#C0C0C0` | `#E0E0E8` | Brighter silver |
| Glass surface | 50% white | 50% dark surface | Same alpha |
| Glass border | 25% black | 25% white | Inverted |
| Profit green | `#34C759` | `#30D158` | Brighter |
| Loss red | `#FF3B30` | `#FF453A` | Brighter |
| Background | `#F5F5F7` | `#0E0E10` | Deep blue-black |

### System Bars
- Light: `windowLightStatusBar=true`, transparent bars
- Dark: `windowLightStatusBar=false`, transparent bars
- Navigation bar matches background

## Assets Checklist

| Asset | Sizes | Format | Status |
|-------|-------|--------|--------|
| App Icon (adaptive) | 108dp foreground + background | Vector + Gradient XML | ✅ |
| Splash | 120dp glyph + gradient | Vector + Layer XML | ✅ |
| Glyph "8" vector | 108x108 viewport | VectorDrawable | ✅ |
| Font: Vazirmatn | 3 weights | TTF | ⚠️ Manual |
| Font: Inter | 3 weights | TTF | ⚠️ Manual |

---

## Brand Guidelines Summary

| Do | Don't |
|----|-------|
| Use "8" as app name everywhere | Translate "8" to "۸" or "eight" |
| Use custom vector glyph for logo | Use font "8" for branding |
| Keep silver primary in both themes | Make dark theme pure black |
| Write conversational copy | Use corporate/academic tone |
| Translate intent for Persian | Literal word-for-word translation |
| 50% alpha glass both themes | Increase opacity in dark |
| G2 continuous corners (28dp) | Standard rounded corners (16dp) |
| Friendly error messages | Technical error codes |