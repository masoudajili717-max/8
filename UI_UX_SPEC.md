# UI/UX Specification - "8" Trading Journal

## Design Language

### Core Philosophy
**"iOS feel + Liquid Glass + Trading precision"**

- **Animations**: Spring-based, interruptible, 60fps
- **Corners**: G2 continuous (28dp cards, 24dp sheets, 16dp buttons)
- **Glass**: Backdrop blur (API 33+), semi-transparent fallback (API 26-32)
- **Navigation**: Cupertino-style (bottom tabs, swipe back, large titles)
- **Haptics**: Light impact on primary actions, selection change

### Visual Hierarchy
```
Screen
  └─ App Bar (optional, large title style)
      └─ Content (LazyColumn/Column)
          ├─ Section Header (TitleMedium, Primary color)
          ├─ Glass Cards (28dp radius, 50% alpha surface, 25% border)
          │   ├─ Primary Content (BodyLarge/TitleMedium)
          │   ├─ Secondary (BodySmall, TextSecondary)
          │   └─ Actions (IconButton, 48dp touch)
          └─ Empty State (Glyph + Title + Body + Action)
```

---

## Screen Specifications

### 1. Splash Screen
```
Fullscreen (edge-to-edge)
├─ Background: Gradient (Light: #F5F5F7→#E5E5EA, Dark: #0E0E10→#1C1C1E)
├─ Center: Glyph "8" (120dp)
│   ├─ Scale: 0 → 1 (spring, 600ms)
│   ├─ Rotation: 0 → 360° (cubic, 800ms)
│   └─ Shimmer: Gradient sweep (linear, 1200ms)
├─ Below: "8" (DisplayMedium, Primary, fade-in)
├─ Below: Tagline (BodyLarge, TextSecondary, fade-in)
└─ Bottom: CircularProgressIndicator (Primary, 32dp, 3dp stroke)
```
**Duration**: 2s auto-navigate to Home

---

### 2. Home Screen (Dashboard)
```
Column (16dp margins, 16dp spacing)
├─ Header Row
│   ├─ "8" (DisplaySmall, Primary)
│   ├─ "Your glass journal for trading mastery" (BodyMedium, TextSecondary)
│   └─ Glyph "8" (40dp, Primary)
├─ Stats Grid (2x2, 12dp gap)
│   ├─ Today's P&L (AnimatedPnL, HeadlineMedium)
│   ├─ Win Rate (%, TrendingUp icon)
│   ├─ Open Trades (count, PendingActions icon)
│   └─ Account Balance ($, AccountBalanceWallet icon)
├─ Overall P&L Card (full width, trend indicator)
├─ Quick Actions Row (2 cards, 100dp height)
│   ├─ Add Trade (AddCircle icon) → Nav: AddTradeScreen
│   └─ Quick Add 3min (FlashOn icon) → Nav: QuickAddTradeScreen
└─ Recent Trades Section
    ├─ "Recent Trades" (TitleMedium) + "View All" (LabelMedium, Primary)
    └─ LazyColumn (200dp max, TradeListItems)
        └─ Empty: Glyph + "No trades yet" + "Start logging your first trade!"
```

**Interactions**:
- Pull-to-refresh (optional)
- Tap stat card → Navigate to relevant screen
- Tap trade → Navigate to detail (future)
- Long press trade → Edit

---

### 3. Trades Screen
```
Column (16dp margins, 16dp spacing)
├─ Header Row
│   ├─ "Trades" (DisplaySmall, Primary)
│   ├─ "X trades logged" (BodyMedium, TextSecondary)
│   ├─ Quick Add (FlashOn, 48dp GlassCard)
│   └─ Add Trade (Add, 48dp GlassCard)
├─ Filter Bar (GlassCard, 0 elevation)
│   ├─ Search Field (TextField, leading Search icon, trailing Clear)
│   └─ Filter Chips Row (Result, Session, Setup, Clear)
│       └─ Selected state: PrimaryContainer, else SurfaceContainerHighest
└─ Trades List (LazyColumn, fill)
    ├─ TradeListItem (72dp, GlassCard)
    │   ├─ Left: Symbol (TitleMedium) + DirectionBadge + ResultBadge
    │   ├─ Middle: DateTime + Session (BodySmall, TextSecondary)
    │   ├─ Setup Type (LabelSmall, Primary) if exists
    │   └─ Right: AnimatedPnL (TitleMedium) + R-Multiple (LabelSmall)
    └─ Empty State (GlassCard, fill)
        ├─ Glyph (64dp, 30% alpha)
        ├─ "No trades yet" / "No matching trades"
        └─ "Start logging your first trade!"
```

**Filter Chips**:
- Result: ALL / WIN / LOSS / BREAKEVEN / OPEN
- Session: London / New York / Asian / Custom
- Setup: User-defined tags
- Clear: Only visible when any filter active

---

### 4. Add Trade Screen (Full Form)
```
Column (16dp margins, 16dp spacing, scrollable)
├─ Header
│   ├─ "Add Trade" / "Edit Trade" (DisplaySmall, Primary)
│   └─ Close (IconButton)
├─ REQUIRED FIELDS Section (TitleSmall, Primary)
│   ├─ Symbol (TextField, uppercase, single line)
│   ├─ Direction (2 GlassCards: LONG📈 / SHORT📉, green/red tint)
│   ├─ Entry DateTime (GlassCard, shows picker)
│   ├─ Entry Price (TextField, decimal)
│   ├─ Size (TextField, decimal)
│   ├─ Stop Loss (TextField, decimal)
│   ├─ Take Profit (TextField, decimal)
│   └─ Fee (TextField, decimal, default 0)
├─ OPTIONAL FIELDS Section
│   ├─ Exit DateTime (GlassCard, optional)
│   ├─ Exit Price (TextField, decimal)
│   ├─ Account (GlassCard, dropdown)
│   ├─ Setup Type (GlassCard, dropdown from tags)
│   └─ Session (TextField, single line)
├─ PSYCHOLOGY Section
│   ├─ Entry Reason (TextField, 2 lines, "One sentence")
│   ├─ Exit Reason (TextField, 2 lines, "One sentence")
│   ├─ Rule Adherence (5 GlassCards: 1-5 + Clear)
│   ├─ Pre-Trade Mental (5 GlassCards: 1-5 + Clear)
│   └─ Post-Trade Mental (5 GlassCards: 1-5 + Clear)
└─ Save Button (Primary, fill width, 56dp)
    "Save" / "Update" (TitleMedium, OnPrimary)
```

**Validation**:
- Symbol, Entry Price, Size, Stop Loss required
- Real-time P&L/R-Multiple calculation preview (optional)
- Disable Save until required fields valid

---

### 5. Quick Add Trade Screen (3-Minute)
```
Column (16dp margins, 16dp spacing)
├─ Header
│   ├─ "Quick Add (3 min)" (DisplaySmall, Primary)
│   └─ Close (IconButton)
├─ "Log a trade in 3 minutes flat" (BodyMedium, TextSecondary)
├─ 5 Critical Fields
│   ├─ Symbol (TextField, uppercase)
│   ├─ Direction (LONG/SHORT GlassCards)
│   ├─ Entry Price (TextField, decimal)
│   ├─ Size (TextField, decimal)
│   └─ Stop Loss (TextField, decimal)
├─ Optional Quick Fields
│   ├─ Account (GlassCard, dropdown)
│   └─ Session (TextField)
├─ "Log Trade Now" Button (Primary, 56dp, TitleMedium)
└─ "Fill in details later from the trades list" (BodySmall, TextSecondary)
```

**Auto-filled**:
- Entry DateTime = now
- Fee = 0
- Entry Reason = "Quick entry"
- All qualitative = null

---

### 6. Analytics Screen
```
Column (16dp margins, 16dp spacing)
├─ Header
│   ├─ "Analytics" (DisplaySmall, Primary)
│   └─ "Deep dive into your performance" (BodyMedium, TextSecondary)
├─ Key Stats (2x2 grid, StatCards)
│   ├─ Total P&L ($, AttachMoney)
│   ├─ Win Rate (%, TrendingUp)
│   ├─ Profit Factor (Scale, ∞ if no losses)
│   ├─ Avg R-Multiple (Straighten)
│   ├─ Max Drawdown ($, ShowChart)
│   └─ Expectancy ($, Psychology)
├─ Equity Curve (GlassCard, 200dp)
│   ├─ "Equity Curve" (TitleMedium)
│   └─ Canvas Line Chart (green/red fill, 3dp stroke)
├─ P&L Calendar (GlassCard, 200dp)
│   ├─ "P&L Calendar" (TitleMedium)
│   └─ 30-day heatmap (green/red squares, aspect 1:1)
├─ PSYCHOLOGY MIRROR (GlassCard, Innovation Badge)
│   ├─ "Psychology Mirror" + "✨ Innovation" badge
│   └─ Horizontal Bars (MentalState 5→1)
│       ├─ Label (80dp)
│       ├─ Win Rate Bar (0-100%, state color, 16dp height)
│       ├─ Win Rate % (50dp)
│       ├─ Trade Count n=X (40dp)
│       └─ Avg P&L (AnimatedPnL, 80dp)
└─ Breakdowns (LazyColumn, GlassCard each)
    ├─ By Session
    ├─ By Day of Week
    ├─ By Hour (00-23)
    ├─ By Symbol
    └─ By Setup
        └─ BreakdownItem: Label | Win% | P&L | AvgR | Count
```

---

### 7. Rules Screen
```
Column (16dp margins, 16dp spacing)
├─ Header
│   ├─ "My Rules" (DisplaySmall, Primary)
│   ├─ "X rules defined" (BodyMedium, TextSecondary)
│   └─ Add Rule (Add, 48dp GlassCard)
└─ Rules List (LazyColumn)
    ├─ RuleItem (80dp, GlassCard)
    │   ├─ Checkbox (active toggle)
    │   ├─ Title (TitleMedium, dimmed if inactive)
    │   ├─ Description (BodySmall, 2 lines, TextSecondary)
    │   ├─ Category Chip (PrimaryContainer, LabelSmall)
    │   ├─ Created Date (LabelSmall, TextSecondary)
    │   └─ ChevronRight (24dp)
    └─ Empty: Glyph + "No rules yet" + "Create your first rule..."
```

**Add/Edit Rule Dialog** (future):
- Title (required)
- Description (optional)
- Category (dropdown: Risk, Entry, Exit, Psychology, General)
- Active toggle

---

### 8. Settings Screen
```
Column (16dp margins, 16dp spacing)
├─ "Settings" (DisplaySmall, Primary)
├─ GENERAL Section (GlassCard)
│   ├─ Initial Balance (TextField, $, decimal)
│   └─ Base Currency (Text, USD)
├─ APPEARANCE Section (GlassCard)
│   ├─ Theme (3 GlassCards: Light☀️ / Dark🌙 / System📱)
│   └─ Language (2 GlassCards: English / فارسی)
├─ SECURITY Section (GlassCard)
│   ├─ Biometric Lock (Switch, Primary thumb)
│   └─ Auto-lock Timeout (Text, minutes)
├─ DATA Section (GlassCard)
│   ├─ Export Data (GlassCard button → CSV export)
│   └─ Backup & Restore (GlassCard button)
└─ ABOUT Section (GlassCard)
    ├─ Version (1.0.0)
    └─ Privacy: "100% offline — no cloud, no tracking"
```

---

### 9. Empty States (Consistent Pattern)
```
GlassCard (fill, min 200dp)
└─ Column (center)
    ├─ Glyph/Icon (48-64dp, 30% alpha)
    ├─ Title (TitleMedium, TextSecondary)
    ├─ Body (BodyMedium, 50% alpha)
    └─ Action Button (optional, Primary)
```

---

## Component Specifications

### GlassCard
```kotlin
// API 33+: Mochi Compose
Mochi(theme = rememberMochiTheme(), elevation = 4.dp) { content() }

// API <33: Fallback
Surface(
    color = if (isDark) Color(0x802C2C2E) else Color(0x80E5E5EA),
    border = BorderStroke(1.dp, if (isDark) Color(0x40FFFFFF) else Color(0x40000000)),
    shape = RoundedCornerShape(28.dp)
)
```

### StatCard
- Height: 100dp
- Padding: 16dp
- Layout: Row (Left: Column Title+Value+Trend, Right: Icon 32dp)
- Tap: Navigate to detail

### TradeListItem
- Height: 72dp
- Padding: 16dp
- Left: Symbol + Badges
- Middle: DateTime + Session + Setup
- Right: P&L + R-Multiple

### DirectionBadge / ResultBadge
- Pill shape (GlassCardShape)
- 50% alpha background, full color text
- LONG/Profit: Green | SHORT/Loss: Red

### AnimatedNumber / AnimatedPnL
- `animateFloatAsState` with spring (damping 0.8, stiffness 200)
- Color: Profit green / Loss red / Neutral
- Prefix: + for profit, - for loss

### Glyph8Icon
- Custom VectorDrawable
- Sizes: 40dp (home header), 48dp (empty), 120dp (splash)
- Color: Primary (silver)

---

## Navigation

### Bottom Navigation (Persistent)
```
GlassBottomNav (80dp, 24dp top corners)
├─ Home (House icon, "Home")
├─ Trades (Receipt icon, "Trades")
├─ Analytics (BarChart icon, "Analytics")
├─ Rules (Rule icon, "Rules")
└─ Settings (Settings icon, "Settings")
```

**Active State**: Primary color, filled icon
**Inactive**: TextSecondary, outlined icon

### Navigation Graph
```
Splash → Home (pop splash)
Home → Trades, Analytics, Rules, Settings, AddTrade, QuickAdd
Trades → AddTrade, QuickAdd, EditTrade, TradeDetail
Analytics → (self-contained)
Rules → AddRule, EditRule
Settings → Language, Theme, Biometric, Export
```

---

## RTL / LTR Behavior

### Layout Direction
```kotlin
// Automatic via Theme.kt
CompositionLocalProvider(LocalLayoutDirection provides 
    if (locale.language == "fa") LayoutDirection.Rtl else LayoutDirection.Ltr)
```

### Mirrored (Automatic)
- Navigation icons (back, drawer)
- Text alignment (start/end)
- Horizontal stacks (Row)
- Badge positions
- Filter chip order

### NOT Mirrored (Manual)
- Chart axes (time always left→right)
- Direction badges (LONG/SHORT)
- Trend icons (TrendingUp/Down)
- Glyph "8" orientation

### Number Formatting
```kotlin
// Persian locale → Persian-Indic digits
NumberFormat.getNumberInstance(locale).format(number)

// English locale → Western digits
```

---

## Dark Mode Details

### Color Adjustments
| Element | Light | Dark | Rule |
|---------|-------|------|------|
| Glass Surface | 50% #E5E5EA | 50% #2C2C2E | Same alpha |
| Glass Border | 25% #000000 | 25% #FFFFFF | Inverted |
| Primary | #C0C0C0 | #E0E0E8 | Brighter |
| Profit | #34C759 | #30D158 | Brighter |
| Loss | #FF3B30 | #FF453A | Brighter |
| Background | #F5F5F7 | #0E0E10 | Deep blue-black |

### System Bars
```kotlin
// Light
windowLightStatusBar = true
windowLightNavigationBar = true
statusBarColor = transparent
navigationBarColor = transparent

// Dark
windowLightStatusBar = false
windowLightNavigationBar = false
```

---

## Motion & Animation

### Standard Transitions
| Transition | Duration | Easing |
|------------|----------|--------|
| Screen push/pop | 300ms | MaterialStandard |
| Bottom nav switch | 150ms | Linear |
| Card press | 100ms | Spring(damping=0.8) |
| Switch/Checkbox | 200ms | Spring(damping=0.9) |
| Splash glyph scale | 600ms | Spring(damping=0.6) |
| Splash glyph rotation | 800ms | CubicOut |
| Splash shimmer | 1200ms | Linear |

### Reduced Motion
```kotlin
// Check animatorDurationScale
if (animatorDurationScale == 0f) {
    // Disable springs, use instant
}
```

---

## Accessibility

### Contrast (All Themes)
- Primary text on background: 12:1+ (AAA)
- Secondary text on background: 7:1+ (AAA)
- Primary button: 4.5:1+ (AA)
- Glass card content: 4.5:1+ (AA)

### Touch Targets
- Minimum: 48x48dp
- Bottom nav: 56x56dp
- Icon buttons: 48x48dp
- List items: 72dp height

### Screen Reader
- `contentDescription` on all interactive
- Live regions for P&L updates
- Heading hierarchy (h1→h2→h3)

### Font Scaling
- Supports up to 200% font size
- `sp` units for all text
- Layout adapts (no clipping)

---

## Error & Empty States

### Error Toast/Snackbar
```
GlassCard (bottom, 16dp margins)
├─ Row
│   ├─ Error Icon (Error, 24dp)
│   ├─ Message (BodyMedium, OnError)
│   └─ Dismiss (IconButton, Close)
```

### Empty State Template
```
GlassCard (center, min 200dp)
├─ Icon/Glyph (48-64dp, 30% alpha)
├─ Title (TitleMedium, TextSecondary)
├─ Body (BodyMedium, 50% alpha)
└─ Action (optional, Primary button)
```

### Form Validation
- Inline error under field (BodySmall, Error color)
- Shake animation on submit if invalid
- Focus first invalid field

---

## Performance Budgets

| Metric | Target |
|--------|--------|
| App start (cold) | < 2s |
| Screen transition | < 300ms |
| List scroll (60fps) | < 16ms/frame |
| Glass fallback render | < 8ms |
| Database query (1000 trades) | < 50ms |
| CSV export (1000 trades) | < 1s |
| APK size (debug) | < 50MB |
| APK size (release) | < 20MB |

---

## Testing Scenarios

### Visual Regression
- Light/Dark themes all screens
- RTL/LTR all screens
- Font scaling 100%/150%/200%
- API 26, 28, 30, 33, 34, 36

### Functional
- Add trade → appears in list → analytics updates
- Quick add → minimal fields → saved
- Export CSV → open in Sheets → correct data
- Theme toggle → instant, no restart
- Language toggle → instant, RTL flips
- Biometric → locks app → unlock works

### Edge Cases
- 10,000 trades (performance)
- Very long symbol names
- Negative prices (crypto)
- Zero size trades
- Missing optional fields
- Corrupt database (recovery)