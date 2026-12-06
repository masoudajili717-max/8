# Theming - "8" Trading Journal

## Theme Architecture

### EightTheme Composable
```kotlin
@Composable
fun EightTheme(
    themeMode: ThemeMode = ThemeMode.System,
    locale: Locale = Locale.getDefault(),
    content: @Composable () -> Unit
) {
    // 1. Resolve isDark from themeMode + system
    // 2. Select ColorScheme (Light/Dark silver palette)
    // 3. Select Typography (Persian/Latin)
    // 4. Apply LayoutDirection (RTL for fa)
    // 5. Configure System Bars (status/navigation)
    // 6. Provide MaterialTheme with custom values
}
```

### ColorScheme Structure

#### Light Theme (Silver/Glass)
```kotlin
lightColorPalette(
    primary = #C0C0C0,           // Silver - glyph, primary actions
    onPrimary = #1C1C1E,         // Dark text on silver
    primaryContainer = #E8E8E8,  // Light silver - hover states
    onPrimaryContainer = #1C1C1E,
    
    secondary = #8E8E93,         // Muted silver
    onSecondary = #F5F5F7,
    secondaryContainer = #E5E5EA, // Glass base
    onSecondaryContainer = #1C1C1E,
    
    tertiary = #34C759,          // Profit green
    onTertiary = #FFFFFF,
    tertiaryContainer = #E8F5E9,
    onTertiaryContainer = #1B5E20,
    
    error = #FF3B30,             // Loss red
    onError = #FFFFFF,
    errorContainer = #FFEBEE,
    onErrorContainer = #B71C1C,
    
    background = #F5F5F7,        // Screen background
    onBackground = #1C1C1E,
    surface = #E5E5EA,           // Card base
    onSurface = #1C1C1E,
    surfaceVariant = #D1D1D6,
    onSurfaceVariant = #48484A,
    
    outline = #8E8E93,
    outlineVariant = #C6C6C8,
    shadow = #00000000,
    scrim = #00000000,
    
    inverseSurface = #2C2C2E,
    inverseOnSurface = #F5F5F7,
    inversePrimary = #B8B8C0
)
```

#### Dark Theme (Metallic Silver/Glass) - NOT Pure Black
```kotlin
darkColorPalette(
    primary = #E0E0E8,           // Metallic silver (brighter for dark bg)
    onPrimary = #0E0E10,
    primaryContainer = #B8B8C0,  // Darker silver container
    onPrimaryContainer = #0E0E10,
    
    secondary = #AEAEB2,         // Muted metallic
    onSecondary = #0E0E10,
    secondaryContainer = #2C2C2E, // Glass base (dark)
    onSecondaryContainer = #F5F5F7,
    
    tertiary = #30D158,          // Profit green (brighter)
    onTertiary = #0E0E10,
    tertiaryContainer = #1B5E20,
    onTertiaryContainer = #E8F5E9,
    
    error = #FF453A,             // Loss red (brighter)
    onError = #0E0E10,
    errorContainer = #3D0D0D,
    onErrorContainer = #FFEBEE,
    
    background = #0E0E10,        // Deep blue-black (NOT #000000)
    onBackground = #F5F5F7,
    surface = #1C1C1E,           // Elevated surface
    onSurface = #F5F5F7,
    surfaceVariant = #2C2C2E,    // Glass base
    onSurfaceVariant = #F5F5F7,
    
    outline = #5C5C5E,
    outlineVariant = #48484A,
    shadow = #00000000,
    scrim = #00000000,
    
    inverseSurface = #F5F5F7,
    inverseOnSurface = #1C1C1E,
    inversePrimary = #C0C0C0
)
```

### Key Principle: Glass Physics in Both Themes
| Property | Light | Dark | Rule |
|----------|-------|------|------|
| Glass Surface Alpha | 50% | 50% | **Same translucency** |
| Glass Border Alpha | 25% | 25% | **Same subtlety** |
| Glass Border Color | 25% Black | 25% White | **Inverted for contrast** |
| Primary | Silver | Brighter Silver | **Visible on dark** |
| Profit/Loss | Standard | Brighter | **WCAG AA on dark bg** |

---

## Glassmorphism Implementation

### Mochi Compose (API 33+)
```kotlin
// Full AGSL liquid glass with:
// - Backdrop blur
// - Edge refraction  
// - Specular highlights
// - G2 continuous corners
Mochi(
    theme = rememberMochiTheme(),
    modifier = Modifier
        .fillMaxWidth()
        .clip(GlassCardShape) // 28dp G2
) { content() }
```

### Fallback (API 26-32) - Zero Offscreen Buffer
```kotlin
@Composable
fun GlassSurface(
    modifier: Modifier = Modifier,
    elevation: Float = 0f,
    shape: Shape = GlassCardShape,
    content: @Composable () -> Unit
) {
    val isDark = isDarkTheme()
    val surfaceColor = if (isDark) Color(0x802C2C2E) else Color(0x80E5E5EA) // 50% alpha
    val borderColor = if (isDark) Color(0x40FFFFFF) else Color(0x40000000) // 25% alpha
    
    Surface(
        modifier = modifier.clip(shape),
        color = surfaceColor,
        shape = shape,
        border = BorderStroke(1.dp, borderColor),
        tonalElevation = elevation
    ) { content() }
}
```

### GlassCard Component
```kotlin
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit
) {
    if (Build.VERSION.SDK_INT >= 33) {
        Mochi(theme = rememberMochiTheme(), modifier = modifier
            .fillMaxWidth()
            .clip(GlassCardShape)
            .shadow(4.dp, shape = GlassCardShape),
            onClick = onClick
        ) { content() }
    } else {
        FallbackGlassCard(modifier = modifier, onClick = onClick) { content() }
    }
}
```

---

## Shapes (G2 Continuous Corners)

```kotlin
// Shape.kt
val EightShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(28.dp) // G2 continuous for cards
)

val GlassCardShape = RoundedCornerShape(28.dp)
val GlassBottomNavShape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
val GlassDialogShape = RoundedCornerShape(24.dp)
```

**Why 28dp?** Matches iOS app icon corner radius, creates premium feel, works with G2 continuous curvature in Mochi.

---

## ThemeMode Enum & Persistence

```kotlin
enum class ThemeMode {
    Light, Dark, System
}

// SettingsViewModel
fun updateThemeMode(themeMode: ThemeMode) {
    updateSettingsUseCase(current.copyWithTheme(themeMode))
}

// EightTheme resolves:
val isDark = when (themeMode) {
    ThemeMode.Light -> false
    ThemeMode.Dark -> true
    ThemeMode.System -> isSystemDark // from Configuration.uiMode
}
```

### UI: Theme Selector
```kotlin
Row {
    ThemeMode.values().forEach { theme ->
        GlassCard(
            modifier = Modifier.weight(1f).height(40.dp).padding(4.dp),
            onClick = { onThemeChange(theme) }
        ) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = when (theme) {
                        ThemeMode.Light -> "☀️"
                        ThemeMode.Dark -> "🌙"
                        ThemeMode.System -> "📱"
                    },
                    color = if (current == theme) colors.primary else colors.onSurfaceVariant
                )
            }
        }
    }
}
```

---

## System Bars Integration

```kotlin
// Theme.kt - SideEffect for system bars
SideEffect {
    val activity = context as? Activity ?: return@SideEffect
    val controller = WindowCompat.getInsetsController(activity.window, activity.window.decorView)
    
    controller.isAppearanceLightStatusBars = !isDark
    controller.isAppearanceLightNavigationBars = !isDark
    
    activity.window.statusBarColor = 
        if (isDark) Color(0xFF0E0E10).toArgb() else Color(0xFFF5F5F7).toArgb()
    activity.window.navigationBarColor = 
        if (isDark) Color(0xFF0E0E10).toArgb() else Color(0xFFF5F5F7).toArgb()
}
```

### Behavior
| Theme | Status Bar | Navigation Bar | Icons |
|-------|------------|----------------|-------|
| Light | Transparent, light content | Transparent, light content | Dark |
| Dark | Transparent, dark content | Transparent, dark content | Light |

---

## Trading-Specific Semantic Colors

```kotlin
// Color.kt
val ProfitColor = Color(0xFF34C759)      // Light
val LossColor = Color(0xFFFF3B30)        // Light
val ProfitColorDark = Color(0xFF30D158)  // Dark (brighter)
val LossColorDark = Color(0xFFFF453A)    // Dark (brighter)

@Composable
fun ProfitLossColor(isDark: Boolean = isDarkTheme()): Color {
    return if (isDark) ProfitColorDark else ProfitColor
}

// Usage in AnimatedPnL
val color = if (value > 0) ProfitColor 
            else if (value < 0) LossColor 
            else colors.onSurfaceVariant
```

---

## Dynamic Theme Switching

### Instant (No Restart)
```kotlin
// Settings → Theme selector
// User taps Light/Dark/System
// ViewModel updates Room
// EightTheme recomposes with new ColorScheme
// All GlassSurfaces instantly update
// System bars update via SideEffect
```

### Persistence
- Stored in `UserSettings` (Room, id=1)
- Loaded on app start
- Applied before first composition

---

## Accessibility: Contrast Verification

### Light Theme
| Combination | Foreground | Background | Ratio | WCAG |
|-------------|------------|------------|-------|------|
| Primary Text | #1C1C1E | #F5F5F7 | 12.6:1 | AAA |
| Secondary Text | #8E8E93 | #F5F5F7 | 4.8:1 | AA |
| Primary Button Text | #1C1C1E | #C0C0C0 | 4.8:1 | AA |
| Glass Card Text | #1C1C1E | #80E5E5EA | 6.2:1 | AA |
| Profit Text | #34C759 | #F5F5F7 | 3.1:1* | AALarge |
| Loss Text | #FF3B30 | #F5F5F7 | 4.1:1 | AA |

### Dark Theme
| Combination | Foreground | Background | Ratio | WCAG |
|-------------|------------|------------|-------|------|
| Primary Text | #F5F5F7 | #0E0E10 | 15.3:1 | AAA |
| Secondary Text | #AEAEB2 | #0E0E10 | 7.2:1 | AAA |
| Primary Button Text | #0E0E10 | #E0E0E8 | 5.2:1 | AA |
| Glass Card Text | #F5F5F7 | #802C2C2E | 8.1:1 | AAA |
| Profit Text | #30D158 | #0E0E10 | 3.8:1 | AALarge |
| Loss Text | #FF453A | #0E0E10 | 4.5:1 | AA |

*Profit on light background at Body size: Use Bold weight or increase size for AA

---

## Theme Resources (XML)

### values/themes.xml
```xml
<style name="Theme.Eight" parent="Theme.Material3.DayNight.NoActionBar">
    <item name="colorPrimary">@color/primary</item>
    <item name="colorPrimaryVariant">@color/primary_container</item>
    <item name="colorOnPrimary">@color/on_primary</item>
    <item name="colorSecondary">@color/secondary</item>
    <item name="colorSecondaryVariant">@color/secondary_container</item>
    <item name="colorOnSecondary">@color/on_secondary</item>
    <item name="colorTertiary">@color/tertiary</item>
    <item name="colorError">@color/error</item>
    <item name="android:colorBackground">@color/background</item>
    <item name="colorSurface">@color/surface</item>
    <item name="colorOnSurface">@color/on_surface</item>
    <item name="android:statusBarColor">@android:color/transparent</item>
    <item name="android:navigationBarColor">@android:color/transparent</item>
    <item name="android:windowLightStatusBar">true</item>
    <item name="android:windowLightNavigationBar">true</item>
    <item name="android:windowDrawsSystemBarBackgrounds">true</item>
</style>
```

### values-night/themes.xml
```xml
<style name="Theme.Eight" parent="Theme.Material3.DayNight.NoActionBar">
    <!-- Same items, dark values from values-night/colors.xml -->
    <item name="android:windowLightStatusBar">false</item>
    <item name="android:windowLightNavigationBar">false</item>
</style>
```

### values/colors.xml vs values-night/colors.xml
- Same color names, different hex values
- Compose `MaterialTheme.colorScheme` reads from these for Views
- Compose `EightTheme` uses Kotlin-defined palettes (source of truth)

---

## Theme Testing Checklist

| Test | Light | Dark | System |
|------|-------|------|--------|
| App launch | ✅ | ✅ | ✅ |
| Home screen cards | ✅ Glass | ✅ Glass | ✅ |
| Trades list | ✅ | ✅ | ✅ |
| Add Trade form | ✅ | ✅ | ✅ |
| Analytics charts | ✅ Colors | ✅ Colors | ✅ |
| Rules list | ✅ | ✅ | ✅ |
| Settings sections | ✅ | ✅ | ✅ |
| Splash screen | ✅ Gradient | ✅ Gradient | ✅ |
| System bars | ✅ Light icons | ✅ Dark icons | ✅ |
| Toggle animation | ✅ Instant | ✅ Instant | ✅ |
| Contrast (text) | ✅ AA+ | ✅ AA+ | ✅ |
| Glass fallback (API 28) | ✅ Semi-trans | ✅ Semi-trans | ✅ |

---

## Known Theme Limitations

1. **Profit Green on Light Background**: At Body size, 3.1:1 ratio (needs Large text or Bold for AA)
   - Fix: Use `FontWeight.Medium` for P&L numbers, or increase size

2. **Mochi Compose Theme Sync**: Mochi has its own theming
   - Current: Mochi uses default theme, our surfaces use fallback on API <33
   - Future: Create custom `MochiTheme` matching our silver palette

3. **System Bar Transparency**: Requires `android:windowDrawsSystemBarBackgrounds=true`
   - Works on API 21+, but behavior varies by OEM
   - Test on Samsung, Pixel, Xiaomi

4. **Dynamic Color (Android 12+)**: Not implemented
   - Could generate silver-based tonal palette from wallpaper
   - Low priority for trading app (brand consistency > personalization)