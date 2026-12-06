# Architecture - "8" Trading Journal

## Layer Diagram

```
┌─────────────────────────────────────────────────────────────────┐
│                        UI LAYER (Compose)                       │
│  ┌──────────┐ ┌──────────┐ ┌──────────┐ ┌──────────┐ ┌───────┐ │
│  │  Home    │ │ Trades   │ │Analytics │ │ Rules    │ │Settings│ │
│  │ Screen   │ │ Screen   │ │ Screen   │ │ Screen   │ │ Screen │ │
│  └────┬─────┘ └────┬─────┘ └────┬─────┘ └────┬─────┘ └───┬───┘ │
│       │            │            │            │            │     │
│  ┌────▼────────────▼────────────▼────────────▼────────────▼───┐ │
│  │              ViewModels (HiltViewModel)                     │ │
│  │  HomeVM │ TradesVM │ AddTradeVM │ QuickAddVM │ AnalyticsVM │ │
│  │ RulesVM │ SettingsVM │ SplashVM                            │ │
│  └────┬────────────────────────────────────────────────────┬───┘ │
└───────│────────────────────────────────────────────────────│─────┘
        │                                                    │
        ▼                                                    ▼
┌─────────────────────────────────────────────────────────────────┐
│                      DOMAIN LAYER                               │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────────────┐  │
│  │  Models      │  │  Repository  │  │  UseCases            │  │
│  │  Trade       │  │  Interfaces  │  │  GetTradesUseCase    │  │
│  │  Account     │  │  TradeRepo   │  │  AddTradeUseCase     │  │
│  │  Rule        │  │  AccountRepo │  │  UpdateTradeUseCase  │  │
│  │  SetupTag    │  │  RuleRepo    │  │  CalculateStatsUC    │  │
│  │  UserSettings│  │  SettingsRepo│  │  ExportTradesUC      │  │
│  │  Enums       │  │  SetupTagRepo│  │  ...                 │  │
│  └──────────────┘  └──────────────┘  └──────────────────────┘  │
└───────│────────────────────────────────────────────────────│─────┘
        │                                                    │
        ▼                                                    ▼
┌─────────────────────────────────────────────────────────────────┐
│                       DATA LAYER                                │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────────────┐  │
│  │  Room DB     │  │  Repository  │  │  Export              │  │
│  │  JournalDB   │  │  Impls       │  │  CsvExporter         │  │
│  │  TradeDao    │  │  TradeRepoImpl│ │  (MediaStore)        │  │
│  │  AccountDao  │  │  AccountRepoI│  │                      │  │
│  │  RuleDao     │  │  RuleRepoImpl│  │  Biometric           │  │
│  │  SetupTagDao │  │  SettingsRepoI│ │  BiometricAuth       │  │
│  │  SettingsDao │  │  SetupTagRepoI│ │                      │  │
│  │  Converters  │  │              │  │                      │  │
│  └──────────────┘  └──────────────┘  └──────────────────────┘  │
└─────────────────────────────────────────────────────────────────┘
```

## Package Structure

```
com.eight.journal
├── EightApplication.kt              # Hilt Application
├── MainActivity.kt                  # Single Activity, Compose NavHost
├── data/
│   ├── local/
│   │   ├── dao/                     # TradeDao, AccountDao, RuleDao, SetupTagDao, SettingsDao
│   │   ├── converter/               # TypeConverters (DateTime, Enums, Locale)
│   │   ├── entity/                  # TradeEntity, AccountEntity, RuleEntity, SetupTagEntity, SettingsEntity
│   │   └── JournalDatabase.kt       # RoomDatabase @Database(entities, version=1)
│   ├── repository/                  # TradeRepositoryImpl, AccountRepositoryImpl, ...
│   └── export/
│       └── CsvExporter.kt           # MediaStore.Downloads export
├── domain/
│   ├── model/                       # Trade, Account, Rule, SetupTag, UserSettings, Enums
│   ├── repository/                  # TradeRepository, AccountRepository, ... (interfaces)
│   └── usecase/                     # GetTradesUseCase, AddTradeUseCase, CalculateStatsUseCase, ...
├── ui/
│   ├── theme/
│   │   ├── Color.kt                 # Light/Dark silver palettes, glass colors
│   │   ├── Type.kt                  # Typography (Vazirmatn + Inter, Persian/Latin)
│   │   ├── Shape.kt                 # G2 continuous corners (28dp cards)
│   │   └── Theme.kt                 # EightTheme, GlassSurface, GlassCard
│   ├── components/
│   │   └── GlassComponents.kt       # GlassCard, GlassBottomNav, Glyph8Icon, AnimatedNumber, StatCard
│   ├── navigation/
│   │   ├── NavRoutes.kt             # Route constants
│   │   └── NavGraph.kt              # NavHost + composable routes
│   ├── home/
│   │   ├── HomeScreen.kt
│   │   └── HomeViewModel.kt
│   ├── trades/
│   │   ├── TradesScreen.kt
│   │   ├── TradesViewModel.kt
│   │   ├── AddTradeScreen.kt
│   │   ├── AddTradeViewModel.kt
│   │   ├── QuickAddTradeScreen.kt
│   │   └── QuickAddTradeViewModel.kt
│   ├── analytics/
│   │   ├── AnalyticsScreen.kt
│   │   └── AnalyticsViewModel.kt
│   ├── rules/
│   │   ├── RulesScreen.kt
│   │   └── RulesViewModel.kt
│   ├── settings/
│   │   ├── SettingsScreen.kt
│   │   └── SettingsViewModel.kt
│   └── splash/
│       ├── SplashScreen.kt
│       └── SplashActivity.kt
└── di/
    ├── DatabaseModule.kt            # Room DAOs
    ├── RepositoryModule.kt          # Repository impls + CsvExporter
    └── UseCaseModule.kt             # All UseCases
```

## Data Flow

### Read Flow (Reactive)
```
UI (Compose)
  └─► ViewModel.collectAsStateWithLifecycle()
        └─► UseCase (Flow)
              └─► Repository Interface
                    └─► RepositoryImpl
                          └─► Room DAO (Flow)
                                └─► SQLite → Entity → Domain Model
```

### Write Flow
```
UI Event
  └─► ViewModel (suspend fun)
        └─► UseCase (suspend)
              └─► Repository Interface
                    └─► RepositoryImpl
                          └─► Room DAO (suspend)
                                └─► SQLite INSERT/UPDATE/DELETE
```

### Export Flow
```
User taps Export
  └─► ViewModel → ExportTradesUseCase
        └─► TradeRepository.getAllForExport() → List<Trade>
        └─► CsvExporter.exportTrades(trades)
              └─► MediaStore.Downloads.insert() → Uri
              └─► OutputStream.write(csvBytes)
              └─► Return Uri → UI shows success toast
```

### Biometric Flow
```
App launch / Settings enable
  └─► BiometricAuth.authenticate()
        └─► BiometricPrompt.show()
              └─► User auth → CryptoObject cipher
              └─► On success → decrypt/encrypt settings
```

## Key Technical Decisions

| Aspect | Choice | Why |
|--------|--------|-----|
| **Architecture** | Clean Architecture (Data/Domain/UI) | Testability, separation of concerns, swap implementations |
| **DI** | Hilt | Compile-time safety, ViewModel integration, standard Android |
| **Database** | Room + KSP | Type-safe SQL, reactive Flow, compile-time verification |
| **Async** | Coroutines + Flow | Structured concurrency, lifecycle-aware collection |
| **Navigation** | Compose Navigation | Single Activity, type-safe routes, bottom nav support |
| **State** | StateFlow + collectAsStateWithLifecycle | Reactive, lifecycle-aware, no leaks |
| **Theme** | Material3 + Custom Glass | System theming + brand glassmorphism |
| **RTL** | CompositionLocalProvider + Locale | Full RTL mirroring, dynamic language |
| **Export** | MediaStore.Downloads | No permissions, user-controlled, API 26+ |
| **Charts** | Custom Canvas | Zero deps, glass-styled, performant |

## Entity Relationships

```
Account (1) ──────< (N) Trade
Rule (1) ────────< (N) Trade  [via ruleAdherenceScore reference]
SetupTag (1) ────< (N) Trade  [via setupType string reference]
UserSettings (1) ──── (1) App  [Singleton, id=1]
```

## Testing Strategy

| Layer | Tool | Coverage Target |
|-------|------|-----------------|
| Domain (UseCases) | JUnit + Turbine | 90%+ |
| Data (Repository) | JUnit + Room in-memory | 80%+ |
| UI (ViewModels) | JUnit + Turbine | 70%+ |
| UI (Compose) | Compose Test + Paparazzi | Snapshot tests |
| Integration | AndroidTest + Hilt | Critical flows |

## Performance Considerations

- **Flow sharing**: `.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), initialValue)`
- **Lazy lists**: `LazyColumn` for trades, analytics breakdowns
- **Image loading**: Coil for screenshots (memory cache + disk cache)
- **Database**: Room indexes on `symbol`, `entryDateTime`, `accountId`
- **Recomposition**: `remember` for stable lambdas, `derivedStateOf` for computed values
- **Glass fallback**: No `RenderEffect` on API < 33 = zero offscreen buffer