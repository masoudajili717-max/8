# Build & Install Instructions for "8" Trading Journal

## Prerequisites
- **JDK 17** or higher
- **Android SDK** with API 36 (Android 14)
- **Gradle 8.10+** (included via wrapper)
- **Git** (optional, for version control)

## Quick Start

### 1. Clone/Download Project
```bash
cd D:/8
```

### 2. Add Font Files (REQUIRED)
Before building, place font files in `app/src/main/res/font/`:
- `vazirmatn_regular.ttf`, `vazirmatn_medium.ttf`, `vazirmatn_semibold.ttf`
- `inter_regular.ttf`, `inter_medium.ttf`, `inter_semibold.ttf`

See `FONT_INSTRUCTIONS.md` for download links.

### 3. Build Debug APK
```bash
# Windows
gradlew.bat assembleDebug

# Linux/Mac
./gradlew assembleDebug
```

### 4. Install on Device/Emulator
```bash
# Via ADB
adb install -r app/build/outputs/apk/debug/app-debug.apk

# Or use Android Studio: Run > Run 'app'
```

## Build Variants
- `debug` - Debuggable, no minification, test signing
- `release` - Minified, ProGuard optimized, requires signing config

## Gradle Commands
```bash
# Clean build
gradlew clean assembleDebug

# Run lint checks
gradlew lint

# Run unit tests
gradlew test

# Run instrumented tests (requires device/emulator)
gradlew connectedAndroidTest

# Generate APK for release (requires signing config)
gradlew assembleRelease

# Print dependency tree
gradlew app:dependencies
```

## Troubleshooting

### Build Fails - Missing Fonts
```
Error: Resource not found: @font/vazirmatn_regular
```
**Fix**: Add font files to `app/src/main/res/font/` as per `FONT_INSTRUCTIONS.md`

### KSP/Room Errors
```
Error: Cannot find Room database implementation
```
**Fix**: Run `gradlew clean` then rebuild. Ensure KSP version matches Kotlin version.

### Mochi Compose / Glass Effect Not Working
- Glass effects require **API 33+** (Android 13)
- On API < 33, fallback surfaces are used automatically
- Test on API 33+ emulator/device for full glassmorphism

### Hilt/Dagger Errors
```
Error: Hilt component not found
```
**Fix**: Ensure `@HiltAndroidApp` on Application class, `@AndroidEntryPoint` on Activities, `@HiltViewModel` on ViewModels.

## Project Structure
```
D:/8/
├── app/
│   ├── build.gradle.kts          # App module config
│   ├── src/main/
│   │   ├── AndroidManifest.xml   # Permissions, activities
│   │   ├── java/com/eight/journal/
│   │   │   ├── EightApplication.kt
│   │   │   ├── MainActivity.kt
│   │   │   ├── data/             # Room, Repository, Export
│   │   │   ├── domain/           # Models, Repository interfaces, UseCases
│   │   │   ├── ui/               # Compose screens, ViewModels, Theme, Components
│   │   │   └── di/               # Hilt modules
│   │   └── res/                  # Strings, Colors, Themes, Drawables, Fonts
│   └── proguard-rules.pro
├── build.gradle.kts              # Root project config
├── settings.gradle.kts           # Module inclusion
├── gradle.properties             # Gradle settings
├── gradle/wrapper/               # Gradle wrapper
├── FONT_INSTRUCTIONS.md          # Font setup guide
└── BUILD_INSTALL.md              # This file
```

## Verification Checklist
After building and installing, verify:
- [ ] App launches with "8" splash screen (animated glyph)
- [ ] Home screen shows P&L cards with glassmorphism
- [ ] Navigation bottom bar works (Home, Trades, Analytics, Settings)
- [ ] Add Trade form opens and saves
- [ ] Quick Add (3-min) form works
- [ ] Trades list displays with filters
- [ ] Analytics shows equity curve, calendar, psychology mirror
- [ ] Rules screen allows adding rules
- [ ] Settings: Theme toggle, Language switch (EN/FA), Biometric
- [ ] CSV Export saves to Downloads folder
- [ ] Dark/Light themes both preserve silver/glass palette
- [ ] RTL layout works correctly in Persian
- [ ] App name shows as "8" in launcher

## Known Limitations
- Font files must be added manually (licensing)
- Glassmorphism requires API 33+ for full effect
- Biometric requires device with fingerprint/face sensor
- Charts are simplified (Canvas-based); consider MPAndroidChart for production

## Privacy Verification
- No internet permission in manifest
- No analytics SDKs (Firebase, Mixpanel, etc.)
- No crash reporting SDKs
- All data stored locally in Room SQLite
- Backup only via Android's built-in backup (user-controlled)
- Export uses MediaStore (user-initiated, no auto-upload)

## Support
For issues, check:
1. Build output for specific error messages
2. Logcat for runtime crashes
3. Gradle version compatibility (JDK 17 + Gradle 8.10 + AGP 8.7)