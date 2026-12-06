# Typography & Localization - "8" Trading Journal

## Font Pair Decision

### Selected: Vazirmatn (Persian) + Inter (Latin)

| Attribute | Vazirmatn | Inter |
|-----------|-----------|-------|
| **Script** | Arabic/Persian/Urdu | Latin/Cyrillic/Greek |
| **Weights Used** | Regular (400), Medium (500), SemiBold (600) | Regular (400), Medium (500), SemiBold (600) |
| **Variable Font** | Available but NOT used | Available but NOT used |
| **File Format** | TTF (static weights) | TTF (static weights) |
| **License** | OFL 1.1 | OFL 1.1 |
| **Source** | github.com/rastikerdar/vazirmatn | github.com/rsms/inter |

### Why Not Variable Fonts?
- Compose variable font support experimental
- Static weights = predictable line heights, no layout shift
- 3 weights × 2 fonts = 6 TTF files (~180KB total)
- Simpler build, no runtime font parsing

### Glyph "8" Harmony
- **Inter's "8"**: Geometric, monolinear, perfect circles → matches custom vector glyph
- **Vazirmatn's "8"**: Persian-Indic ۸ distinct but harmonious weight
- **Custom vector**: G2 continuous curvature, independent of fonts

---

## Font File Placement

```
app/src/main/res/font/
├── vazirmatn_regular.ttf
├── vazirmatn_medium.ttf
├── vazirmatn_semibold.ttf
├── inter_regular.ttf
├── inter_medium.ttf
└── inter_semibold.ttf
```

**Download Instructions**: See `FONT_INSTRUCTIONS.md`

---

## Typography Scale (Material3 Mapping)

### Latin (Inter) - Default
| Style | Size | Weight | Line Height | Letter Spacing |
|-------|------|--------|-------------|----------------|
| Display Large | 57sp | SemiBold | 64sp | -0.25sp |
| Display Medium | 45sp | SemiBold | 52sp | 0sp |
| Display Small | 36sp | SemiBold | 44sp | 0sp |
| Headline Large | 32sp | SemiBold | 40sp | 0sp |
| Headline Medium | 28sp | SemiBold | 36sp | 0sp |
| Headline Small | 24sp | SemiBold | 32sp | 0sp |
| Title Large | 22sp | SemiBold | 28sp | 0sp |
| Title Medium | 16sp | Medium | 24sp | 0.15sp |
| Title Small | 14sp | Medium | 20sp | 0.1sp |
| Body Large | 16sp | Regular | 24sp | 0.5sp |
| Body Medium | 14sp | Regular | 20sp | 0.25sp |
| Body Small | 12sp | Regular | 16sp | 0.4sp |
| Label Large | 14sp | Medium | 20sp | 0.1sp |
| Label Medium | 12sp | Medium | 16sp | 0.5sp |
| Label Small | 11sp | Medium | 16sp | 0.5sp |

### Persian (Vazirmatn) - RTL Locale
| Style | Size | Weight | Line Height | Letter Spacing |
|-------|------|--------|-------------|----------------|
| Display Large | 57sp | SemiBold | 64sp | -0.25sp |
| Display Medium | 45sp | SemiBold | 52sp | 0sp |
| Display Small | 36sp | SemiBold | 44sp | 0sp |
| Headline Large | 32sp | SemiBold | 40sp | 0sp |
| Headline Medium | 28sp | SemiBold | 36sp | 0sp |
| Headline Small | 24sp | SemiBold | 32sp | 0sp |
| Title Large | 22sp | SemiBold | 28sp | 0sp |
| Title Medium | 16sp | Medium | 24sp | 0.15sp |
| Title Small | 14sp | Medium | 20sp | 0.1sp |
| Body Large | 16sp | Regular | 24sp | 0.5sp |
| Body Medium | 14sp | Regular | 20sp | 0.25sp |
| Body Small | 12sp | Regular | 16sp | 0.4sp |
| Label Large | 14sp | Medium | 20sp | 0.1sp |
| Label Medium | 12sp | Medium | 16sp | 0.5sp |
| Label Small | 11sp | Medium | 16sp | 0.5sp |

**Note**: Same scale, different font family. Vazirmatn has slightly different visual weight at same nominal weight.

---

## FontFamily Definitions (Compose)

```kotlin
// Type.kt
val VazirmatnFontFamily = FontFamily(
    Font(R.font.vazirmatn_regular, FontWeight.Normal),
    Font(R.font.vazirmatn_medium, FontWeight.Medium),
    Font(R.font.vazirmatn_semibold, FontWeight.SemiBold)
)

val InterFontFamily = FontFamily(
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_medium, FontWeight.Medium),
    Font(R.font.inter_semibold, FontWeight.SemiBold)
)

// Theme.kt - Automatic selection
val typography = if (isPersian) EightTypographyPersian else EightTypography

// ProvideTextStyle for default fallback
ProvideTextStyle(
    value = TextStyle(
        fontFamily = if (isPersian) VazirmatnFontFamily else InterFontFamily,
        fontSize = 14.sp
    )
) { content() }
```

---

## Localization Strategy

### String Resources
```
res/
├── values/
│   └── strings.xml          # English (default)
└── values-fa/
    └── strings.xml          # Persian
```

### Locale Detection & Switching

```kotlin
// SettingsViewModel
fun updateLocale(locale: Locale) {
    val config = resources.configuration.apply {
        setLocale(locale)
        setLayoutDirection(locale)
    }
    resources.updateConfiguration(config, resources.displayMetrics)
    // Persist to DataStore/Room
    // Recreate Activity for full RTL flip
}
```

### Supported Locales
| Language | Locale Code | RTL | Status |
|----------|-------------|-----|--------|
| English | `en` (or `en-US`) | No | ✅ Complete |
| Persian | `fa` (or `fa-IR`) | Yes | ✅ Complete |

### Adding New Languages
1. Create `values-<lang>/strings.xml`
2. Translate all strings (friendly tone, not literal)
3. Add to LanguageSelector UI
4. Test RTL if applicable

---

## RTL/LTR Implementation

### Layout Direction
```kotlin
// Theme.kt - Automatic via CompositionLocalProvider
val layoutDirection = if (locale.language == "fa") 
    LayoutDirection.Rtl else LayoutDirection.Ltr

CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
    content()
}
```

### Automatic Mirroring (Compose handles)
- `Row` → horizontal order reversed
- `Navigation` icons (back, drawer)
- Text alignment (`TextAlign.Start` → right in RTL)
- `Icon` with `autoMirrored = true` (default for Material icons)
- Modifier padding `start/end` instead of `left/right`

### Manual Handling Required
```kotlin
// Charts: Time axis always left→right
// Direction badges: LONG/SHORT not mirrored
// Trend icons: TrendingUp/Down not mirrored
// Glyph "8": Never mirrored
// Custom directional icons: Explicit RTL check
```

### Number Formatting
```kotlin
// Extension for locale-aware formatting
fun Double.formatNumber(locale: Locale = Locale.getDefault()): String {
    return NumberFormat.getNumberInstance(locale).format(this)
}

// Usage:
val pnl = 1234.56
Text(text = pnl.formatNumber(locale)) 
// en: "1,234.56"
// fa: "۱٬۲۳۴.۵۶" (Persian-Indic digits)
```

### Date Formatting
```kotlin
// Kotlinx-datetime with locale
val formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy").withLocale(locale)
Text(text = dateTime.format(formatter))
// en: "Dec 06, 2026"
// fa: "۰۶ دی ۱۴۰۵" (requires Jalali calendar - future)
// Current: Gregorian with Persian digits
```

### Persian Digits
| Western | Persian-Indic | Arabic-Indic |
|---------|---------------|--------------|
| 0 | ۰ | ٠ |
| 1 | ۱ | ١ |
| 2 | ۲ | ٢ |
| 3 | ۳ | ٣ |
| 4 | ۴ | ٤ |
| 5 | ۵ | ٥ |
| 6 | ۶ | ٦ |
| 7 | ۷ | ٧ |
| 8 | ۸ | ٨ |
| 9 | ۹ | ٩ |

**Vazirmatn renders Persian-Indic (۰-۹) by default for `fa` locale**

---

## Dynamic Language Change

### Current Implementation
```kotlin
// SettingsScreen → LanguageSelector
// User taps English / فارسی
// ViewModel.updateLocale(Locale("en")) or Locale("fa")
// Activity.recreate() for full flip
```

### UX Flow
1. User opens Settings → Language
2. Taps "English" or "فارسی"
3. Brief loading indicator (optional)
4. Activity recreates (screen flash ~200ms)
5. New language + RTL/LTR applied everywhere

### Persistence
- Locale saved in `UserSettings` (Room)
- Loaded on app start via `SettingsRepository`
- Applied in `EightTheme` before first composition

---

## Translation Guidelines

### Tone Mapping

| English Tone | Persian Equivalent | NOT Literal |
|--------------|-------------------|-------------|
| "Let's log a trade!" | "بریم یه معامله ثبت کنیم!" | ❌ "بیایید معامله‌ای را ثبت کنیم" |
| "No trades yet" | "هنوز معامله‌ای ثبت نشده" | ✅ Natural |
| "Fill in details later" | "بقیه جزئیات رو بعداً پر کن" | ❌ "م restantes detalles después" |
| "Something went wrong" | "چیزی اشتباه رفت" | ❌ "خطایی رخ داده است" |
| "Quick add (3 min)" | "ثبت سریع (۳ دقیقه)" | ✅ Concise |

### Forbidden Patterns
| English | Bad Persian | Good Persian |
|---------|-------------|--------------|
| "Please enter..." | "لطفاً ... را وارد کنید" | ".... رو وارد کن" |
| "Successfully saved" | "با موفقیت ذخیره شد" | "ذخیره شد!" |
| "Error occurred" | "خطا رخ داد" | "چیزی اشتباه رفت" |
| "Are you sure?" | "آیا مطمئن هستید؟" | "حقیقتش می‌خوای حذف کنی؟" |

### Technical Terms (Keep English or Standard Persian)
| Term | Persian |
|------|---------|
| Stop Loss | حد ضرر |
| Take Profit | حد سود |
| Entry/Exit | ورود/خروج |
| Long/Short | لینگ/شورت (common) or خرید/فروش |
| P&L | P&L or سود/زیان |
| R-Multiple | آر-مالتیپل or R |
| Drawdown | دراداون |
| Setup | ستاپ |
| Session | سشن |

---

## Font Fallback Chain

```kotlin
// If custom fonts fail to load
FontFamily(
    Font(R.font.vazirmatn_regular, FontWeight.Normal),
    Font(R.font.vazirmatn_medium, FontWeight.Medium),
    Font(R.font.vazirmatn_semibold, FontWeight.SemiBold),
    // Fallback to system
    Font(FontFamily.Default, FontWeight.Normal),
    Font(FontFamily.Default, FontWeight.Medium),
    Font(FontFamily.Default, FontWeight.Bold)
)
```

### System Fallbacks
- **Persian**: Noto Sans Arabic (Android 7+), Roboto (older)
- **Latin**: Roboto (Android default)
- **Symbols**: Noto Sans Symbols

---

## Testing Checklist

| Test | English | Persian |
|------|---------|---------|
| All strings display | ✅ | ✅ |
| RTL layout correct | N/A | ✅ |
| Numbers format correctly | 1,234.56 | ۱٬۲۳۴.۵۶ |
| Dates format correctly | Dec 06, 2026 | ۰۶ دی ۱۴۰۵* |
| Font weights render | Regular/Med/Semi | Regular/Med/Semi |
| Glyph "8" not from font | ✅ Vector | ✅ Vector |
| Line heights consistent | ✅ | ✅ |
| No text clipping at 200% | ✅ | ✅ |

*Requires Jalali calendar implementation (future)

---

## Accessibility

### Font Scaling
- All text in `sp` (scale-independent pixels)
- Supports system font size 85%-200%
- Test at 200%: no clipping, scrolling works

### Screen Readers
- Persian: TalkBack reads Persian correctly
- English: TalkBack reads English correctly
- Mixed content: Language detection per element

### Contrast
- Text on glass surfaces: 4.5:1+ verified
- Works in both Light/Dark themes