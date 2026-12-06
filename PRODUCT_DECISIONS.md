# Product Decisions - "8" Trading Journal

## Decision Matrix

| # | Decision Area | Choice | Rationale |
|---|---------------|--------|-----------|
| 1 | **Glass Library** | **Mochi Compose 0.3.0** (`io.github.feice11:mochi-compose:0.3.0`) | Maven Central, G2 corners, AGSL built-in, Material3 independent, stable API |
| 2 | **Font Pair** | **Vazirmatn (Persian) + Inter (Latin)** - Regular/Medium/SemiBold | Visual harmony with glyph "8", smaller APK, better UI hinting, OFL license |
| 3 | **RTL/LTR Strategy** | CompositionLocalProvider + Locale-aware formatters, dynamic change with Activity recreation | Full RTL mirroring, Persian digits, Jalali dates, no hardcoded text |
| 4 | **Innovation Delta (2/3)** | **Quick 3-min Entry** + **Psychology Mirror** | Highest impact: reduces logging friction + unique behavioral insight |
| 5 | **Glyph "8" Branding** | Custom VectorDrawable (G2 continuous), Adaptive Icon with monochrome layer | Scalable, memorable, distinct from text, works at all sizes |
| 6 | **Theme Strategy** | Silver palette preserved in both themes, glass alpha/border inverted in dark | Not "dark mode = black", maintains glass identity, WCAG AA contrast |
| 7 | **Database** | Room + KSP, single module, 5 entities | Type-safe, reactive Flow, compile-time SQL verification |
| 8 | **DI** | Hilt (standard Android) | Compile-time validation, ViewModel integration, testing support |
| 9 | **Navigation** | Compose Navigation with type-safe routes | Single Activity, bottom nav + nested graphs |
| 10 | **Export** | MediaStore.Downloads + ACTION_CREATE_DOCUMENT (no FileProvider complexity) | User-controlled, no permissions beyond media, works on all API 26+ |
| 11 | **Biometric** | BiometricPrompt with CryptoObject, fallback to device credential | Hardware-backed, no biometric data exposure |
| 12 | **State Management** | StateFlow + Compose collectAsStateWithLifecycle | Reactive, lifecycle-aware, no memory leaks |
| 13 | **Charts** | Custom Canvas (EquityCurve, Calendar, Psychology) | Zero dependencies, glass-styled, performant |
| 14 | **Splash** | Animated Glyph "8" (scale + rotation + shimmer), 2s duration | Brand reinforcement, perceived performance |
| 15 | **Copy Tone** | Friendly, conversational ("بریم یه ترید ثبت کنیم!") in both languages | Reduces anxiety, builds habit, differentiates from corporate apps |

---

## Innovation Delta Implementation Details

### 1. Quick 3-Minute Entry (`QuickAddTradeScreen`)
**Fields (5 critical):**
1. Symbol (auto-uppercase)
2. Direction (LONG/SHORT large buttons)
3. Entry Price
4. Size
5. Stop Loss

**Optional (shown but not required):**
- Account selector
- Session

**Auto-filled:**
- Entry DateTime = now
- Fee = 0
- Entry Reason = "Quick entry"
- All qualitative fields = null

**Flow:** Open → Fill 5 fields → Tap "Log Trade Now" → Saved → Back to list (≤3 min)

### 2. Psychology Mirror (`AnalyticsScreen` - dedicated section)
**Correlation Chart:** Pre-Trade Mental State (1-5) vs Win Rate / Avg P&L
- X-axis: Mental State (Very Negative → Very Positive)
- Y-axis: Win Rate (%) + Avg P&L bars
- Data: All closed trades with pre-trade mental state recorded
- Insight: "You win 73% when Positive vs 31% when Negative"

**Implementation:**
```kotlin
// ViewModel computes:
val psychologyMirror = trades
    .filter { it.preTradeMentalState != null }
    .groupBy { it.preTradeMentalState!! }
    .mapValues { (state, ts) ->
        PsychologyPoint(
            mentalState = state,
            trades = ts.size,
            winRate = ts.count { it.result == WIN } / ts.size * 100,
            avgPnl = ts.sumOf { it.netPnl ?: 0.0 } / ts.size
        )
    }
```

---

## Open Questions Resolved

| Question | Resolution |
|----------|------------|
| Mochi vs liquid-glass fallback? | Custom semi-transparent surface fallback (no offscreen buffer, works API 26+) |
| Font variable vs static? | Static TTF weights (Regular/Medium/SemiBold) - simpler, smaller, reliable |
| Locale change without restart? | Activity recreation required for full RTL flip (standard Android pattern) |
| Dark theme glass color? | Same alpha (50%), inverted border, silver primary preserved |
| CSV export permission? | MediaStore.Downloads (no WRITE_EXTERNAL_STORAGE on API 29+) |
| Biometric on API 26+? | BiometricPrompt works API 28+, fallback to fingerprint API 26-27 |
| Chart library? | Custom Canvas - zero deps, glass-styled, performant enough |
| "8" glyph as text or vector? | **Vector** - custom G2 continuous curves, not font-dependent |

---

## Acceptance Criteria Mapping

| AC # | Criterion | Implementation |
|------|-----------|----------------|
| 1 | Research Findings complete | `RESEARCH_FINDINGS.md` with 6 topics + sources |
| 2 | `./gradlew assembleDebug` compiles | All Kotlin/Compose/Room/Hilt configured |
| 3 | `./gradlew lint` no fatal errors | ProGuard rules, no unused resources |
| 4 | Core features work | Home, Trades, Add/QuickAdd, Analytics, Rules, Settings |
| 5 | Glass effect visible | Mochi Compose on API 33+, fallback on API 26-32 |
| 6 | Fallback works without OOM | No RenderEffect/offscreen buffer on API <33 |
| 7 | Adaptive Icon complete | ic_launcher_foreground + background + monochrome + anydpi-v26 |
| 8 | Name "8" in launcher/settings/splash | String resource + manifest + splash |
| 9 | Bilingual EN/FA + RTL/LTR | values/values-fa strings, LayoutDirection, Locale formatters |
| 10 | Light/Dark themes + contrast | Silver palette both themes, 4.5:1+ contrast |
| 11 | Fonts local + bundled | res/font/ TTF files (see FONT_INSTRUCTIONS.md) |
| 12 | Friendly tone both languages | Strings reviewed for conversational tone |
| 13 | Build & Install docs | `BUILD_INSTALL.md` with commands |
| 14 | Privacy verified | `PRIVACY_VERIFICATION.md` + manifest analysis |
| 15 | 2 Innovation Deltas | Quick Add + Psychology Mirror implemented |