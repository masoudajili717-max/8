# Font Setup Instructions

Place the following font files in `app/src/main/res/font/`:

## Vazirmatn (Persian/Arabic)
- `vazirmatn_regular.ttf` - Regular weight
- `vazirmatn_medium.ttf` - Medium weight
- `vazirmatn_semibold.ttf` - SemiBold weight

Download from: https://github.com/rastikerdar/vazirmatn/releases
License: OFL (Open Font License)

## Inter (Latin)
- `inter_regular.ttf` - Regular weight
- `inter_medium.ttf` - Medium weight
- `inter_semibold.ttf` - SemiBold weight

Download from: https://github.com/rsms/inter/releases
License: OFL (Open Font License)

## Font Pairing Notes
- Vazirmatn + Inter provides excellent visual harmony
- Both support variable fonts (optional - static weights used here)
- Persian digits display correctly in Vazirmatn
- Latin characters display correctly in Inter
- Glyph "8" uses custom vector drawable, NOT font glyph

## Fallback
If font files are missing, the app will fall back to system fonts:
- Persian: Noto Sans Arabic (system)
- Latin: Roboto (system)

The app will still function but without the designed typography.