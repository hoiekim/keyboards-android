@file:Suppress("NonAsciiCharacters", "ObjectPropertyName")

package kim.hoie.keyboards.keyboard.keysets

import kim.hoie.keyboards.keyboard.keys.HangulKey
import kim.hoie.keyboards.keyboard.keys.Key
import kim.hoie.keyboards.keyboard.keys.KeyIcon
import kim.hoie.keyboards.keyboard.keys.LETTER_ㄱ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㄲ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㄴ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㄷ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㄸ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㄹ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅁ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅂ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅃ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅅ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅆ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅇ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅈ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅉ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅊ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅋ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅌ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅍ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅎ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅏ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅐ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅑ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅒ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅓ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅔ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅕ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅖ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅗ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅛ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅜ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅠ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅡ
import kim.hoie.keyboards.keyboard.keys.LETTER_ㅣ
import kim.hoie.keyboards.keyboard.keys.UtilKey
import kim.hoie.keyboards.keyboard.keys.deleteHangulComponent
import kim.hoie.keyboards.keyboard.utils.CUSTOM_GRAY_4

private val ㅂ = HangulKey(firstUnicode = LETTER_ㅂ, secondUnicode = LETTER_ㅃ)
private val ㅈ = HangulKey(firstUnicode = LETTER_ㅈ, secondUnicode = LETTER_ㅉ)
private val ㄷ = HangulKey(firstUnicode = LETTER_ㄷ, secondUnicode = LETTER_ㄸ)
private val ㄱ = HangulKey(firstUnicode = LETTER_ㄱ, secondUnicode = LETTER_ㄲ)
private val ㅅ = HangulKey(firstUnicode = LETTER_ㅅ, secondUnicode = LETTER_ㅆ)
private val ㅁ = HangulKey(firstUnicode = LETTER_ㅁ)
private val ㄴ = HangulKey(firstUnicode = LETTER_ㄴ)
private val ㅇ = HangulKey(firstUnicode = LETTER_ㅇ)
private val ㄹ = HangulKey(firstUnicode = LETTER_ㄹ)
private val ㅎ = HangulKey(firstUnicode = LETTER_ㅎ)
private val ㅋ = HangulKey(firstUnicode = LETTER_ㅋ)
private val ㅌ = HangulKey(firstUnicode = LETTER_ㅌ)
private val ㅊ = HangulKey(firstUnicode = LETTER_ㅊ)
private val ㅍ = HangulKey(firstUnicode = LETTER_ㅍ)
private val ㅏ = HangulKey(LETTER_ㅏ, LETTER_ㅑ, CUSTOM_GRAY_4)
private val ㅐ = HangulKey(LETTER_ㅐ, LETTER_ㅒ, CUSTOM_GRAY_4)
private val ㅓ = HangulKey(LETTER_ㅓ, LETTER_ㅕ, CUSTOM_GRAY_4)
private val ㅔ = HangulKey(LETTER_ㅔ, LETTER_ㅖ, CUSTOM_GRAY_4)
private val ㅗ = HangulKey(LETTER_ㅗ, LETTER_ㅛ, CUSTOM_GRAY_4)
private val ㅜ = HangulKey(LETTER_ㅜ, LETTER_ㅠ, CUSTOM_GRAY_4)
private val ㅡ = HangulKey(LETTER_ㅡ, backgroundColor = CUSTOM_GRAY_4)
private val ㅣ = HangulKey(LETTER_ㅣ, backgroundColor = CUSTOM_GRAY_4)

val hangulBackSpace = UtilKey(
    id = "hangulBackSpace",
    defaultImage = KeyIcon.BACKSPACE,
    onTap = { document, _ ->
        val selectedText = document.selectedText
        if (!selectedText.isNullOrEmpty()) {
            document.deleteBackward()
        } else {
            deleteHangulComponent(document)
        }
    },
)

val shortKoreanKeySet: List<List<Key>> = listOf(
    listOf(ㅂ, ㅈ, ㄷ, ㄱ, ㅅ, ㅗ, ㅐ, ㅔ),
    listOf(ㅁ, ㄴ, ㅇ, ㄹ, ㅎ, ㅓ, ㅏ, ㅣ),
    listOf(shift, ㅋ, ㅌ, ㅊ, ㅍ, ㅜ, ㅡ, blank),
    listOf(changeToSymbols, changeToEnglish, longSpace, enter, hangulBackSpace),
)

val longKoreanKeySet: List<List<Key>> = listOf(
    listOf(ㅂ, ㅈ, ㄷ, ㄱ, ㅅ, ㅗ, ㅐ, ㅔ, changeToSymbols, changeToEnglish),
    listOf(ㅁ, ㄴ, ㅇ, ㄹ, ㅎ, ㅓ, ㅏ, ㅣ, enter, hangulBackSpace),
    listOf(shift, ㅋ, ㅌ, ㅊ, ㅍ, ㅜ, ㅡ, blank, shortSpace),
)
