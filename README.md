# Hoikey for Android

It's an Android keyboard app for English and Korean. The design of the keyboards is inspired by Hangul writing system and it aims to be the most minimalistic and logical typing system and interface. This is the Android version of [Hoikey for iOS](https://github.com/hoiekim/keyboards-ios).

## Setup

1. Install and open Hoikey.
2. Tap **Open keyboard settings** and turn on Hoikey (Settings → System → Keyboard → On-screen keyboard).
3. Tap **Choose keyboard** and pick Hoikey.
4. Try it in the test field.

## How to type

- **English**: the layout has 8 columns. Keys with a small letter in the corner type it on a double tap: `K`→`Q`, `B`→`V`, `Z`→`X`, `W`→`WH`. Space completes contractions typed without an apostrophe (`dont` → `don't`). Sentences start capitalized.
- **Korean**: consonants and vowels combine into syllables as you type. Shift types double consonants (`ㄲ`, `ㄸ`, `ㅃ`, `ㅆ`, `ㅉ`) and double-tapping a vowel types its pair (`ㅏ`→`ㅑ`, `ㅗ`→`ㅛ`, ...). Backspace deletes one letter at a time.
- **Shift**: tap for one capital letter, double-tap for caps lock.
- **Space**: double-tap to type a period.
- **Symbols**: tap `$1` for symbols, or swipe up from it for the number pad. Fields that only take numbers open the number pad.
- **Cursor**: swipe sideways on a letter key to move the cursor. Swipe left on backspace to delete text, and back right to restore it.
- **Repeat**: hold a key to repeat it.
- **Switch keyboards**: hold any layout key (`$1`, `A`, `가`, `123`, ...) for the list of keyboards.
- **Hide**: swipe down from the top center of the keyboard.
- On tablets and in landscape, the keyboard splits into halves at the sides of the screen.

## Building

Requires JDK 17 or newer and the Android SDK (API 36).

```bash
./gradlew assembleDebug
```

```bash
./gradlew testDebugUnitTest
```

The debug APK is written to `app/build/outputs/apk/debug/`.

## Project structure

The code mirrors the iOS app:

- `keyboard/keys`: key types (`EnglishKey`, `HangulKey`, `SymbolKey`, `UtilKey`) and the keyboard state (`KeyInputContext`). Hangul syllable composition lives in `HangulKey.kt`.
- `keyboard/keysets`: the English, Korean, symbols and numbers layouts.
- `keyboard/KeyboardService.kt`: the input method service.
- `keyboard/KeyboardView.kt`: draws the keys and handles touches and gestures.
- `keyboard/InputConnectionDocument.kt`: reads and edits the text field.

## Support

Please use [Github discussions](https://github.com/hoiekim/Keyboards/discussions/categories/q-a) if you have questions or need support.

## Privacy Policy

This app does not collect any user data.

## License

[GNU General Public License Version 3.0](/LICENSE)
