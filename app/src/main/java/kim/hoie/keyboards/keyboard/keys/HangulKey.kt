@file:Suppress("NonAsciiCharacters", "ObjectPropertyName", "PrivatePropertyName")

package kim.hoie.keyboards.keyboard.keys

import kim.hoie.keyboards.keyboard.utils.CUSTOM_GRAY_2
import kim.hoie.keyboards.keyboard.utils.TextDocument
import kim.hoie.keyboards.keyboard.utils.lastCharacter

private const val SYLLABLE_BASE = 0xac00
private const val SYLLABLE_END = 0xd7a3

const val LETTER_ㄱ = 0x3131
const val LETTER_ㄲ = 0x3132
const val LETTER_ㄴ = 0x3134
const val LETTER_ㄷ = 0x3137
const val LETTER_ㄸ = 0x3138
const val LETTER_ㄹ = 0x3139
const val LETTER_ㅁ = 0x3141
const val LETTER_ㅂ = 0x3142
const val LETTER_ㅃ = 0x3143
const val LETTER_ㅅ = 0x3145
const val LETTER_ㅆ = 0x3146
const val LETTER_ㅇ = 0x3147
const val LETTER_ㅈ = 0x3148
const val LETTER_ㅉ = 0x3149
const val LETTER_ㅊ = 0x314a
const val LETTER_ㅋ = 0x314b
const val LETTER_ㅌ = 0x314c
const val LETTER_ㅍ = 0x314d
const val LETTER_ㅎ = 0x314e

const val LETTER_ㅏ = 0x314f
const val LETTER_ㅐ = 0x3150
const val LETTER_ㅑ = 0x3151
const val LETTER_ㅒ = 0x3152
const val LETTER_ㅓ = 0x3153
const val LETTER_ㅔ = 0x3154
const val LETTER_ㅕ = 0x3155
const val LETTER_ㅖ = 0x3156
const val LETTER_ㅗ = 0x3157
const val LETTER_ㅛ = 0x315b
const val LETTER_ㅜ = 0x315c
const val LETTER_ㅠ = 0x3160
const val LETTER_ㅡ = 0x3161
const val LETTER_ㅣ = 0x3163

private const val CHOSEONG_ㄱ = 0x1100
private const val CHOSEONG_ㄲ = 0x1101
private const val CHOSEONG_ㄴ = 0x1102
private const val CHOSEONG_ㄷ = 0x1103
private const val CHOSEONG_ㄸ = 0x1104
private const val CHOSEONG_ㄹ = 0x1105
private const val CHOSEONG_ㅁ = 0x1106
private const val CHOSEONG_ㅂ = 0x1107
private const val CHOSEONG_ㅃ = 0x1108
private const val CHOSEONG_ㅅ = 0x1109
private const val CHOSEONG_ㅆ = 0x110a
private const val CHOSEONG_ㅇ = 0x110b
private const val CHOSEONG_ㅈ = 0x110c
private const val CHOSEONG_ㅉ = 0x110d
private const val CHOSEONG_ㅊ = 0x110e
private const val CHOSEONG_ㅋ = 0x110f
private const val CHOSEONG_ㅌ = 0x1110
private const val CHOSEONG_ㅍ = 0x1111
private const val CHOSEONG_ㅎ = 0x1112

private const val JUNGSEONG_ㅏ = 0x1161
private const val JUNGSEONG_ㅐ = 0x1162
private const val JUNGSEONG_ㅑ = 0x1163
private const val JUNGSEONG_ㅒ = 0x1164
private const val JUNGSEONG_ㅓ = 0x1165
private const val JUNGSEONG_ㅔ = 0x1166
private const val JUNGSEONG_ㅕ = 0x1167
private const val JUNGSEONG_ㅖ = 0x1168
private const val JUNGSEONG_ㅗ = 0x1169
private const val JUNGSEONG_ㅘ = 0x116a
private const val JUNGSEONG_ㅙ = 0x116b
private const val JUNGSEONG_ㅚ = 0x116c
private const val JUNGSEONG_ㅛ = 0x116d
private const val JUNGSEONG_ㅜ = 0x116e
private const val JUNGSEONG_ㅝ = 0x116f
private const val JUNGSEONG_ㅞ = 0x1170
private const val JUNGSEONG_ㅟ = 0x1171
private const val JUNGSEONG_ㅠ = 0x1172
private const val JUNGSEONG_ㅡ = 0x1173
private const val JUNGSEONG_ㅢ = 0x1174
private const val JUNGSEONG_ㅣ = 0x1175

private const val JONGSEONG_PLACEHOLDER = 0x11a7
private const val JONGSEONG_ᆨ = 0x11a8
private const val JONGSEONG_ᆩ = 0x11a9
private const val JONGSEONG_ᆪ = 0x11aa
private const val JONGSEONG_ᆫ = 0x11ab
private const val JONGSEONG_ᆬ = 0x11ac
private const val JONGSEONG_ᆭ = 0x11ad
private const val JONGSEONG_ᆮ = 0x11ae
private const val JONGSEONG_ᆯ = 0x11af
private const val JONGSEONG_ᆰ = 0x11b0
private const val JONGSEONG_ᆱ = 0x11b1
private const val JONGSEONG_ᆲ = 0x11b2
private const val JONGSEONG_ᆳ = 0x11b3
private const val JONGSEONG_ᆴ = 0x11b4
private const val JONGSEONG_ᆵ = 0x11b5
private const val JONGSEONG_ᆶ = 0x11b6
private const val JONGSEONG_ᆷ = 0x11b7
private const val JONGSEONG_ᆸ = 0x11b8
private const val JONGSEONG_ᆹ = 0x11b9
private const val JONGSEONG_ᆺ = 0x11ba
private const val JONGSEONG_ᆻ = 0x11bb
private const val JONGSEONG_ᆼ = 0x11bc
private const val JONGSEONG_ᆽ = 0x11bd
private const val JONGSEONG_ᆾ = 0x11be
private const val JONGSEONG_ᆿ = 0x11bf
private const val JONGSEONG_ᇀ = 0x11c0
private const val JONGSEONG_ᇁ = 0x11c1
private const val JONGSEONG_ᇂ = 0x11c2

class HangulKey(
    firstUnicode: Int,
    secondUnicode: Int? = null,
    private val backgroundColor: Int? = null,
) : Key {
    val first: String = unicodeToString(firstUnicode)
    val second: String? = secondUnicode?.let { unicodeToString(it) }
    override val id: String = "HangulKey_" + if (second == null) first else "${first}_$second"
    override val span: Int = 1
    override val remountOnTap = false
    override val updateButtonImagesOnTap = false

    override fun getTitle(context: KeyInputContext): String {
        if ((context.isShifted || context.isCapsLocked) && second != null) return second
        return first
    }

    override fun getTitleSuperscript(context: KeyInputContext): String? = null

    override fun getImage(context: KeyInputContext): KeyIcon? = null

    override fun getBackgroundColor(context: KeyInputContext): Int = backgroundColor ?: CUSTOM_GRAY_2

    override fun onTap(document: TextDocument, context: KeyInputContext) {
        val isSecond = (context.isShifted && !context.isDoubleTapped()) || context.isCapsLocked
        val key = if (isSecond && second != null) second else first

        val isConsonant = isConsonant(key)
        val isVowel = isVowel(key)

        // invalid key
        if (isConsonant == isVowel) return

        val last = lastCharacter(document.documentContextBeforeInput)
        if (last == null) {
            HangulComposition.isComposing = true
            return document.insertText(key)
        }

        val components = decompose(last)
        if (components == null) {
            HangulComposition.isComposing = true
            return document.insertText(key)
        }

        val (initial, medial, final) = components

        val isDoubleTappedVowel = second != null && context.isDoubleTapped() && isVowel

        if (!HangulComposition.isComposing) {
            document.insertText(key)
        } else if (isDoubleTappedVowel) {
            if (initial != null && medial != null && final == null) {
                val jungseong = letterToJungseong(second!!)!!
                if (jungseong != medial) {
                    document.deleteBackward()
                    val syllable = compose(initial, jungseong)!!
                    document.insertText(syllable)
                } else {
                    document.insertText(key)
                }
            } else {
                if (last != second) document.deleteBackward()
                document.insertText(second!!)
            }
        } else if (initial != null && medial != null && final != null) {
            if (isConsonant) {
                val combined = combineJongseong(final, key)
                if (combined != null) {
                    document.deleteBackward()
                    val syllable = compose(initial, medial, combined)!!
                    document.insertText(syllable)
                } else {
                    document.insertText(key)
                }
            } else {
                val jungseong = letterToJungseong(key)!!
                val split = splitJongseoung(final)
                if (split != null) {
                    val (jongseoung, choseoung) = split
                    val syllable1 = compose(initial, medial, jongseoung)!!
                    val syllable2 = compose(choseoung, jungseong)!!
                    document.deleteBackward()
                    document.insertText(syllable1)
                    document.insertText(syllable2)
                } else {
                    val choseong = jongseongToChoseong(final)!!
                    val syllable1 = compose(initial, medial)!!
                    val syllable2 = compose(choseong, jungseong)!!
                    document.deleteBackward()
                    document.insertText(syllable1)
                    document.insertText(syllable2)
                }
            }
        } else if (initial != null && medial != null) {
            if (isConsonant) {
                val jongseong = letterToJongseong(key)
                if (jongseong != null) {
                    val syllable = compose(initial, medial, jongseong)!!
                    document.deleteBackward()
                    document.insertText(syllable)
                } else {
                    document.insertText(key)
                }
            } else {
                val combined = combineVowels(medial, key)
                if (combined != null) {
                    val syllable = compose(initial, combined)!!
                    document.deleteBackward()
                    document.insertText(syllable)
                } else {
                    document.insertText(key)
                }
            }
        } else if (initial != null && final == null) {
            if (isConsonant) {
                document.insertText(key)
            } else {
                val jungseong = letterToJungseong(key)!!
                val syllable = compose(initial, jungseong)!!
                document.deleteBackward()
                document.insertText(syllable)
            }
        } else {
            document.insertText(key)
        }

        HangulComposition.isComposing = true
    }
}

/**
 * Whether the text before the cursor was typed with the Hangul keys, so that
 * new letters may be combined with it.
 */
object HangulComposition {
    var isComposing = false
}

private fun unicodeToString(unicode: Int): String = String(Character.toChars(unicode))

private fun firstCodePoint(string: String): Int = string.codePointAt(0)

private data class Components(val initial: String?, val medial: String?, val final: String?)

private val initials = intArrayOf(
    CHOSEONG_ㄱ, CHOSEONG_ㄲ, CHOSEONG_ㄴ, CHOSEONG_ㄷ, CHOSEONG_ㄸ, CHOSEONG_ㄹ, CHOSEONG_ㅁ,
    CHOSEONG_ㅂ, CHOSEONG_ㅃ, CHOSEONG_ㅅ, CHOSEONG_ㅆ, CHOSEONG_ㅇ, CHOSEONG_ㅈ, CHOSEONG_ㅉ,
    CHOSEONG_ㅊ, CHOSEONG_ㅋ, CHOSEONG_ㅌ, CHOSEONG_ㅍ, CHOSEONG_ㅎ,
)

private val medials = intArrayOf(
    JUNGSEONG_ㅏ, JUNGSEONG_ㅐ, JUNGSEONG_ㅑ, JUNGSEONG_ㅒ, JUNGSEONG_ㅓ, JUNGSEONG_ㅔ,
    JUNGSEONG_ㅕ, JUNGSEONG_ㅖ, JUNGSEONG_ㅗ, JUNGSEONG_ㅘ, JUNGSEONG_ㅙ, JUNGSEONG_ㅚ,
    JUNGSEONG_ㅛ, JUNGSEONG_ㅜ, JUNGSEONG_ㅝ, JUNGSEONG_ㅞ, JUNGSEONG_ㅟ, JUNGSEONG_ㅠ,
    JUNGSEONG_ㅡ, JUNGSEONG_ㅢ, JUNGSEONG_ㅣ,
)

private val finals = arrayOf(
    null, JONGSEONG_ᆨ, JONGSEONG_ᆩ, JONGSEONG_ᆪ, JONGSEONG_ᆫ, JONGSEONG_ᆬ, JONGSEONG_ᆭ,
    JONGSEONG_ᆮ, JONGSEONG_ᆯ, JONGSEONG_ᆰ, JONGSEONG_ᆱ, JONGSEONG_ᆲ, JONGSEONG_ᆳ,
    JONGSEONG_ᆴ, JONGSEONG_ᆵ, JONGSEONG_ᆶ, JONGSEONG_ᆷ, JONGSEONG_ᆸ, JONGSEONG_ᆹ,
    JONGSEONG_ᆺ, JONGSEONG_ᆻ, JONGSEONG_ᆼ, JONGSEONG_ᆽ, JONGSEONG_ᆾ, JONGSEONG_ᆿ,
    JONGSEONG_ᇀ, JONGSEONG_ᇁ, JONGSEONG_ᇂ,
)

private fun decompose(string: String): Components? {
    if (!isSyllable(string)) return letterToComponent(string)

    val syllableIndex = firstCodePoint(string) - SYLLABLE_BASE
    val initialIndex = syllableIndex / 28 / 21
    val medialIndex = (syllableIndex % (28 * 21)) / 28
    val finalIndex = syllableIndex % 28

    val initial = initials[initialIndex]
    val medial = medials[medialIndex]
    val final = finals[finalIndex]

    return Components(
        unicodeToString(initial),
        unicodeToString(medial),
        final?.let { unicodeToString(it) },
    )
}

private fun compose(initial: String, medial: String, final: String? = null): String? {
    val initialIndex = firstCodePoint(initial) - CHOSEONG_ㄱ
    val medialIndex = firstCodePoint(medial) - JUNGSEONG_ㅏ
    val finalIndex = if (final != null) firstCodePoint(final) - JONGSEONG_PLACEHOLDER else 0
    if (initialIndex !in 0 until 19 || medialIndex !in 0 until 21 || finalIndex !in 0 until 28) {
        return null
    }
    val syllableValue = SYLLABLE_BASE + (initialIndex * 21 * 28) + (medialIndex * 28) + finalIndex
    val syllable = unicodeToString(syllableValue)
    return if (isSyllable(syllable)) syllable else null
}

private fun isConsonant(string: String): Boolean = firstCodePoint(string) in LETTER_ㄱ..LETTER_ㅎ

private fun isVowel(string: String): Boolean = firstCodePoint(string) in LETTER_ㅏ..LETTER_ㅣ

private fun isSyllable(string: String): Boolean = firstCodePoint(string) in SYLLABLE_BASE..SYLLABLE_END

private fun jongseongToChoseong(string: String): String? = when (firstCodePoint(string)) {
    JONGSEONG_ᆨ -> CHOSEONG_ㄱ
    JONGSEONG_ᆩ -> CHOSEONG_ㄲ
    JONGSEONG_ᆫ -> CHOSEONG_ㄴ
    JONGSEONG_ᆮ -> CHOSEONG_ㄷ
    JONGSEONG_ᆯ -> CHOSEONG_ㄹ
    JONGSEONG_ᆷ -> CHOSEONG_ㅁ
    JONGSEONG_ᆸ -> CHOSEONG_ㅂ
    JONGSEONG_ᆺ -> CHOSEONG_ㅅ
    JONGSEONG_ᆻ -> CHOSEONG_ㅆ
    JONGSEONG_ᆼ -> CHOSEONG_ㅇ
    JONGSEONG_ᆽ -> CHOSEONG_ㅈ
    JONGSEONG_ᆾ -> CHOSEONG_ㅊ
    JONGSEONG_ᆿ -> CHOSEONG_ㅋ
    JONGSEONG_ᇀ -> CHOSEONG_ㅌ
    JONGSEONG_ᇁ -> CHOSEONG_ㅍ
    JONGSEONG_ᇂ -> CHOSEONG_ㅎ
    else -> null
}?.let { unicodeToString(it) }

private fun letterToChoseong(string: String): String? = when (firstCodePoint(string)) {
    LETTER_ㄱ -> CHOSEONG_ㄱ
    LETTER_ㄲ -> CHOSEONG_ㄲ
    LETTER_ㄴ -> CHOSEONG_ㄴ
    LETTER_ㄷ -> CHOSEONG_ㄷ
    LETTER_ㄸ -> CHOSEONG_ㄸ
    LETTER_ㄹ -> CHOSEONG_ㄹ
    LETTER_ㅁ -> CHOSEONG_ㅁ
    LETTER_ㅂ -> CHOSEONG_ㅂ
    LETTER_ㅃ -> CHOSEONG_ㅃ
    LETTER_ㅅ -> CHOSEONG_ㅅ
    LETTER_ㅆ -> CHOSEONG_ㅆ
    LETTER_ㅇ -> CHOSEONG_ㅇ
    LETTER_ㅈ -> CHOSEONG_ㅈ
    LETTER_ㅉ -> CHOSEONG_ㅉ
    LETTER_ㅊ -> CHOSEONG_ㅊ
    LETTER_ㅋ -> CHOSEONG_ㅋ
    LETTER_ㅌ -> CHOSEONG_ㅌ
    LETTER_ㅍ -> CHOSEONG_ㅍ
    LETTER_ㅎ -> CHOSEONG_ㅎ
    else -> null
}?.let { unicodeToString(it) }

private fun choseongToLetter(string: String): String? = when (firstCodePoint(string)) {
    CHOSEONG_ㄱ -> LETTER_ㄱ
    CHOSEONG_ㄲ -> LETTER_ㄲ
    CHOSEONG_ㄴ -> LETTER_ㄴ
    CHOSEONG_ㄷ -> LETTER_ㄷ
    CHOSEONG_ㄸ -> LETTER_ㄸ
    CHOSEONG_ㄹ -> LETTER_ㄹ
    CHOSEONG_ㅁ -> LETTER_ㅁ
    CHOSEONG_ㅂ -> LETTER_ㅂ
    CHOSEONG_ㅃ -> LETTER_ㅃ
    CHOSEONG_ㅅ -> LETTER_ㅅ
    CHOSEONG_ㅆ -> LETTER_ㅆ
    CHOSEONG_ㅇ -> LETTER_ㅇ
    CHOSEONG_ㅈ -> LETTER_ㅈ
    CHOSEONG_ㅉ -> LETTER_ㅉ
    CHOSEONG_ㅊ -> LETTER_ㅊ
    CHOSEONG_ㅋ -> LETTER_ㅋ
    CHOSEONG_ㅌ -> LETTER_ㅌ
    CHOSEONG_ㅍ -> LETTER_ㅍ
    CHOSEONG_ㅎ -> LETTER_ㅎ
    else -> null
}?.let { unicodeToString(it) }

private fun letterToJungseong(string: String): String? = when (firstCodePoint(string)) {
    LETTER_ㅏ -> JUNGSEONG_ㅏ
    LETTER_ㅐ -> JUNGSEONG_ㅐ
    LETTER_ㅑ -> JUNGSEONG_ㅑ
    LETTER_ㅒ -> JUNGSEONG_ㅒ
    LETTER_ㅓ -> JUNGSEONG_ㅓ
    LETTER_ㅔ -> JUNGSEONG_ㅔ
    LETTER_ㅕ -> JUNGSEONG_ㅕ
    LETTER_ㅖ -> JUNGSEONG_ㅖ
    LETTER_ㅗ -> JUNGSEONG_ㅗ
    LETTER_ㅛ -> JUNGSEONG_ㅛ
    LETTER_ㅜ -> JUNGSEONG_ㅜ
    LETTER_ㅠ -> JUNGSEONG_ㅠ
    LETTER_ㅡ -> JUNGSEONG_ㅡ
    LETTER_ㅣ -> JUNGSEONG_ㅣ
    else -> null
}?.let { unicodeToString(it) }

private fun letterToJongseong(string: String): String? = when (firstCodePoint(string)) {
    LETTER_ㄱ -> JONGSEONG_ᆨ
    LETTER_ㄲ -> JONGSEONG_ᆩ
    LETTER_ㄴ -> JONGSEONG_ᆫ
    LETTER_ㄷ -> JONGSEONG_ᆮ
    LETTER_ㄸ -> null
    LETTER_ㄹ -> JONGSEONG_ᆯ
    LETTER_ㅁ -> JONGSEONG_ᆷ
    LETTER_ㅂ -> JONGSEONG_ᆸ
    LETTER_ㅃ -> null
    LETTER_ㅅ -> JONGSEONG_ᆺ
    LETTER_ㅆ -> JONGSEONG_ᆻ
    LETTER_ㅇ -> JONGSEONG_ᆼ
    LETTER_ㅈ -> JONGSEONG_ᆽ
    LETTER_ㅉ -> null
    LETTER_ㅊ -> JONGSEONG_ᆾ
    LETTER_ㅋ -> JONGSEONG_ᆿ
    LETTER_ㅌ -> JONGSEONG_ᇀ
    LETTER_ㅍ -> JONGSEONG_ᇁ
    LETTER_ㅎ -> JONGSEONG_ᇂ
    else -> null
}?.let { unicodeToString(it) }

private fun letterToComponent(string: String): Components =
    if (isConsonant(string)) {
        Components(letterToChoseong(string), null, null)
    } else {
        Components(null, letterToJungseong(string), null)
    }

private fun combineJongseong(first: String, second: String): String? {
    val firstUnicode = firstCodePoint(first)
    val secondUnicode = firstCodePoint(second)
    return when {
        firstUnicode == JONGSEONG_ᆨ && secondUnicode == LETTER_ㅅ -> JONGSEONG_ᆪ
        firstUnicode == JONGSEONG_ᆫ && secondUnicode == LETTER_ㅈ -> JONGSEONG_ᆬ
        firstUnicode == JONGSEONG_ᆫ && secondUnicode == LETTER_ㅎ -> JONGSEONG_ᆭ
        firstUnicode == JONGSEONG_ᆯ && secondUnicode == LETTER_ㄱ -> JONGSEONG_ᆰ
        firstUnicode == JONGSEONG_ᆯ && secondUnicode == LETTER_ㅁ -> JONGSEONG_ᆱ
        firstUnicode == JONGSEONG_ᆯ && secondUnicode == LETTER_ㅂ -> JONGSEONG_ᆲ
        firstUnicode == JONGSEONG_ᆯ && secondUnicode == LETTER_ㅅ -> JONGSEONG_ᆳ
        firstUnicode == JONGSEONG_ᆯ && secondUnicode == LETTER_ㅌ -> JONGSEONG_ᆴ
        firstUnicode == JONGSEONG_ᆯ && secondUnicode == LETTER_ㅍ -> JONGSEONG_ᆵ
        firstUnicode == JONGSEONG_ᆯ && secondUnicode == LETTER_ㅎ -> JONGSEONG_ᆶ
        firstUnicode == JONGSEONG_ᆸ && secondUnicode == LETTER_ㅅ -> JONGSEONG_ᆹ
        else -> null
    }?.let { unicodeToString(it) }
}

private fun splitJungseoung(jungseoung: String): Pair<String, String>? =
    when (firstCodePoint(jungseoung)) {
        JUNGSEONG_ㅘ -> JUNGSEONG_ㅗ to JUNGSEONG_ㅏ
        JUNGSEONG_ㅙ -> JUNGSEONG_ㅗ to JUNGSEONG_ㅐ
        JUNGSEONG_ㅚ -> JUNGSEONG_ㅗ to JUNGSEONG_ㅣ
        JUNGSEONG_ㅝ -> JUNGSEONG_ㅜ to JUNGSEONG_ㅓ
        JUNGSEONG_ㅞ -> JUNGSEONG_ㅜ to JUNGSEONG_ㅔ
        JUNGSEONG_ㅟ -> JUNGSEONG_ㅜ to JUNGSEONG_ㅣ
        JUNGSEONG_ㅢ -> JUNGSEONG_ㅡ to JUNGSEONG_ㅣ
        else -> null
    }?.let { (a, b) -> unicodeToString(a) to unicodeToString(b) }

/**
 * Splits a final consonant into the part that stays in the syllable (if any)
 * and the initial consonant that moves to the next syllable.
 */
private fun splitJongseoung(jongseoung: String): Pair<String?, String>? {
    val (stays, moves) = when (firstCodePoint(jongseoung)) {
        JONGSEONG_ᆨ -> null to CHOSEONG_ㄱ
        JONGSEONG_ᆩ -> null to CHOSEONG_ㄲ
        JONGSEONG_ᆪ -> JONGSEONG_ᆨ to CHOSEONG_ㅅ
        JONGSEONG_ᆫ -> null to CHOSEONG_ㄴ
        JONGSEONG_ᆬ -> JONGSEONG_ᆫ to CHOSEONG_ㅈ
        JONGSEONG_ᆭ -> JONGSEONG_ᆫ to CHOSEONG_ㅎ
        JONGSEONG_ᆮ -> null to CHOSEONG_ㄷ
        JONGSEONG_ᆯ -> null to CHOSEONG_ㄹ
        JONGSEONG_ᆰ -> JONGSEONG_ᆯ to CHOSEONG_ㄱ
        JONGSEONG_ᆱ -> JONGSEONG_ᆯ to CHOSEONG_ㅁ
        JONGSEONG_ᆲ -> JONGSEONG_ᆯ to CHOSEONG_ㅂ
        JONGSEONG_ᆳ -> JONGSEONG_ᆯ to CHOSEONG_ㅅ
        JONGSEONG_ᆴ -> JONGSEONG_ᆯ to CHOSEONG_ㅌ
        JONGSEONG_ᆵ -> JONGSEONG_ᆯ to CHOSEONG_ㅍ
        JONGSEONG_ᆶ -> JONGSEONG_ᆯ to CHOSEONG_ㅎ
        JONGSEONG_ᆷ -> null to CHOSEONG_ㅁ
        JONGSEONG_ᆸ -> null to CHOSEONG_ㅂ
        JONGSEONG_ᆹ -> JONGSEONG_ᆸ to CHOSEONG_ㅅ
        JONGSEONG_ᆺ -> null to CHOSEONG_ㅅ
        JONGSEONG_ᆻ -> null to CHOSEONG_ㅆ
        JONGSEONG_ᆼ -> null to CHOSEONG_ㅇ
        JONGSEONG_ᆽ -> null to CHOSEONG_ㅈ
        JONGSEONG_ᆾ -> null to CHOSEONG_ㅊ
        JONGSEONG_ᆿ -> null to CHOSEONG_ㅋ
        JONGSEONG_ᇀ -> null to CHOSEONG_ㅌ
        JONGSEONG_ᇁ -> null to CHOSEONG_ㅍ
        JONGSEONG_ᇂ -> null to CHOSEONG_ㅎ
        else -> return null
    }
    return stays?.let { unicodeToString(it) } to unicodeToString(moves)
}

private fun combineVowels(first: String, second: String): String? {
    val firstUnicode = firstCodePoint(first)
    val secondUnicode = firstCodePoint(second)
    return when {
        firstUnicode == JUNGSEONG_ㅏ && secondUnicode == LETTER_ㅣ -> JUNGSEONG_ㅐ
        firstUnicode == JUNGSEONG_ㅑ && secondUnicode == LETTER_ㅣ -> JUNGSEONG_ㅒ
        firstUnicode == JUNGSEONG_ㅓ && secondUnicode == LETTER_ㅣ -> JUNGSEONG_ㅔ
        firstUnicode == JUNGSEONG_ㅕ && secondUnicode == LETTER_ㅣ -> JUNGSEONG_ㅖ
        firstUnicode == JUNGSEONG_ㅗ && secondUnicode == LETTER_ㅏ -> JUNGSEONG_ㅘ
        firstUnicode == JUNGSEONG_ㅗ && secondUnicode == LETTER_ㅐ -> JUNGSEONG_ㅙ
        firstUnicode == JUNGSEONG_ㅘ && secondUnicode == LETTER_ㅣ -> JUNGSEONG_ㅙ
        firstUnicode == JUNGSEONG_ㅗ && secondUnicode == LETTER_ㅣ -> JUNGSEONG_ㅚ
        firstUnicode == JUNGSEONG_ㅜ && secondUnicode == LETTER_ㅓ -> JUNGSEONG_ㅝ
        firstUnicode == JUNGSEONG_ㅜ && secondUnicode == LETTER_ㅔ -> JUNGSEONG_ㅞ
        firstUnicode == JUNGSEONG_ㅝ && secondUnicode == LETTER_ㅣ -> JUNGSEONG_ㅞ
        firstUnicode == JUNGSEONG_ㅜ && secondUnicode == LETTER_ㅣ -> JUNGSEONG_ㅟ
        firstUnicode == JUNGSEONG_ㅡ && secondUnicode == LETTER_ㅣ -> JUNGSEONG_ㅢ
        else -> null
    }?.let { unicodeToString(it) }
}

fun isSingletonLetter(string: String): Boolean = isConsonant(string) || isVowel(string)

fun deleteHangulComponent(document: TextDocument) {
    val lastString = lastCharacter(document.documentContextBeforeInput) ?: return

    if (HangulComposition.isComposing) {
        val (initial, medial, final) = decompose(lastString) ?: return

        document.deleteBackward()

        if (initial != null && medial != null && final != null) {
            val split = splitJongseoung(final)
            if (split != null) {
                val syllable = compose(initial, medial, split.first)!!
                document.insertText(syllable)
            } else {
                val syllable = compose(initial, medial)!!
                document.insertText(syllable)
            }
        } else if (initial != null && medial != null) {
            val split = splitJungseoung(medial)
            if (split != null) {
                val syllable = compose(initial, split.first)!!
                document.insertText(syllable)
            } else {
                val letter = choseongToLetter(initial)!!
                document.insertText(letter)
            }
        } else {
            HangulComposition.isComposing = false
        }
    } else {
        document.deleteBackward()
    }
}
