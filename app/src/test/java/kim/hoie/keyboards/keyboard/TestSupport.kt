package kim.hoie.keyboards.keyboard

import kim.hoie.keyboards.keyboard.keys.EnglishKey
import kim.hoie.keyboards.keyboard.keys.HangulKey
import kim.hoie.keyboards.keyboard.keys.Key
import kim.hoie.keyboards.keyboard.keys.KeyInputContext
import kim.hoie.keyboards.keyboard.keys.SymbolKey
import kim.hoie.keyboards.keyboard.keysets.shortEnglishKeySet
import kim.hoie.keyboards.keyboard.keysets.shortKoreanKeySet
import kim.hoie.keyboards.keyboard.keysets.shortNumbersKeySet
import kim.hoie.keyboards.keyboard.keysets.shortSymbolsKeySet
import kim.hoie.keyboards.keyboard.utils.TextDocument
import kim.hoie.keyboards.keyboard.utils.lengthOfFirstCharacters
import kim.hoie.keyboards.keyboard.utils.lengthOfLastCharacters

/** An in-memory text field. */
class FakeDocument(initialText: String = "") : TextDocument {
    val text = StringBuilder(initialText)
    var selectionStart = initialText.length
    var selectionEnd = initialText.length

    override val documentContextBeforeInput: String
        get() = text.substring(0, selectionStart)

    override val selectedText: String
        get() = text.substring(selectionStart, selectionEnd)

    override fun insertText(text: String) {
        this.text.replace(selectionStart, selectionEnd, text)
        selectionStart += text.length
        selectionEnd = selectionStart
    }

    override fun deleteBackward() {
        if (selectionStart != selectionEnd) {
            insertText("")
            return
        }
        if (selectionStart == 0) return
        val length = lengthOfLastCharacters(text.substring(0, selectionStart), 1)
        text.delete(selectionStart - length, selectionStart)
        selectionStart -= length
        selectionEnd = selectionStart
    }

    override fun adjustTextPosition(offset: Int) {
        val position = if (offset < 0) {
            val before = text.substring(0, selectionStart)
            selectionStart - lengthOfLastCharacters(before, -offset)
        } else {
            val after = text.substring(selectionEnd)
            selectionEnd + lengthOfFirstCharacters(after, offset)
        }
        selectionStart = position
        selectionEnd = position
    }

    override fun toString() = text.toString()
}

/**
 * Taps keys like a finger would: touch down, then lift. Taps are a second
 * apart unless they are meant to be a double tap.
 */
class Typist(
    val context: KeyInputContext = KeyInputContext(),
    val document: FakeDocument = FakeDocument(),
) {
    private var time = 1000.0

    fun tap(key: Key, secondsAfterLastTap: Double = 1.0): Typist {
        time += secondsAfterLastTap
        val localContext = context.touchDown(key, time)
        context.tap(key, document, localContext)
        return this
    }

    fun doubleTap(key: Key): Typist = tap(key).tap(key, secondsAfterLastTap = 0.1)

    fun type(vararg keys: Key): Typist {
        keys.forEach { tap(it) }
        return this
    }

    val text: String get() = document.toString()
}

private val allKeys: List<Key> =
    (shortEnglishKeySet + shortKoreanKeySet + shortSymbolsKeySet + shortNumbersKeySet).flatten()

fun hangul(letter: String): HangulKey =
    allKeys.filterIsInstance<HangulKey>().first { it.first == letter }

fun english(letter: String): EnglishKey =
    allKeys.filterIsInstance<EnglishKey>().first { it.first == letter }

fun symbol(value: String): SymbolKey =
    allKeys.filterIsInstance<SymbolKey>().first { it.first == value }

fun hangulKeys(vararg letters: String): Array<Key> = letters.map { hangul(it) }.toTypedArray()

fun englishKeys(vararg letters: String): Array<Key> = letters.map { english(it) }.toTypedArray()
