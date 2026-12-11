package kim.hoie.keyboards.keyboard

import kim.hoie.keyboards.keyboard.keys.HangulComposition
import kim.hoie.keyboards.keyboard.keys.KeySetName
import kim.hoie.keyboards.keyboard.keysets.blank
import kim.hoie.keyboards.keyboard.keysets.hangulBackSpace
import kim.hoie.keyboards.keyboard.keysets.shift
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class HangulKeyTest {
    private lateinit var typist: Typist

    @Before
    fun setUp() {
        HangulComposition.isComposing = false
        typist = Typist()
        typist.context.setKeySet(KeySetName.KOREAN)
    }

    private fun type(vararg letters: String): String = typist.type(*hangulKeys(*letters)).text

    @Test
    fun composesSyllables() {
        assertEquals("한글", type("ㅎ", "ㅏ", "ㄴ", "ㄱ", "ㅡ", "ㄹ"))
    }

    @Test
    fun movesFinalConsonantToNextSyllable() {
        assertEquals("가나", type("ㄱ", "ㅏ", "ㄴ", "ㅏ"))
    }

    @Test
    fun combinesFinalConsonants() {
        assertEquals("닭", type("ㄷ", "ㅏ", "ㄹ", "ㄱ"))
    }

    @Test
    fun splitsCombinedFinalConsonantBeforeVowel() {
        assertEquals("갑시", type("ㄱ", "ㅏ", "ㅂ", "ㅅ", "ㅣ"))
    }

    @Test
    fun keepsCombinedFinalConsonantBeforeConsonant() {
        assertEquals("값이", type("ㄱ", "ㅏ", "ㅂ", "ㅅ", "ㅇ", "ㅣ"))
    }

    @Test
    fun combinesVowels() {
        assertEquals("와", type("ㅇ", "ㅗ", "ㅏ"))
        setUp()
        assertEquals("왜", type("ㅇ", "ㅗ", "ㅐ"))
        setUp()
        assertEquals("웨", type("ㅇ", "ㅜ", "ㅓ", "ㅣ"))
        setUp()
        assertEquals("의", type("ㅇ", "ㅡ", "ㅣ"))
        setUp()
        assertEquals("개", type("ㄱ", "ㅏ", "ㅣ"))
    }

    @Test
    fun shiftTypesDoubleConsonant() {
        typist.tap(shift)
        assertEquals("꽃", type("ㄱ", "ㅗ", "ㅊ"))
    }

    @Test
    fun shiftIsReleasedAfterOneLetter() {
        typist.tap(shift)
        assertEquals("까가", type("ㄱ", "ㅏ", "ㄱ", "ㅏ"))
    }

    @Test
    fun doubleTapTypesSecondVowel() {
        typist.type(*hangulKeys("ㄱ")).doubleTap(hangul("ㅏ"))
        assertEquals("갸", typist.text)
        setUp()
        typist.type(*hangulKeys("ㅇ")).doubleTap(hangul("ㅗ"))
        assertEquals("요", typist.text)
    }

    @Test
    fun doubleTapTypesSecondStandaloneVowel() {
        typist.doubleTap(hangul("ㅓ"))
        assertEquals("ㅕ", typist.text)
    }

    @Test
    fun slowRepeatedVowelIsNotDoubleTap() {
        assertEquals("가ㅏ", type("ㄱ", "ㅏ", "ㅏ"))
    }

    @Test
    fun doesNotCombineWithTextTypedBefore() {
        typist = Typist(document = FakeDocument("가"))
        typist.context.setKeySet(KeySetName.KOREAN)
        assertEquals("가ㄴ", type("ㄴ"))
        assertEquals("가나", type("ㅏ"))
    }

    @Test
    fun backspaceDeletesOneLetterAtATime() {
        type("ㅎ", "ㅏ", "ㄴ")
        typist.tap(hangulBackSpace)
        assertEquals("하", typist.text)
        typist.tap(hangulBackSpace)
        assertEquals("ㅎ", typist.text)
        typist.tap(hangulBackSpace)
        assertEquals("", typist.text)
    }

    @Test
    fun backspaceSplitsCombinedLetters() {
        type("ㄷ", "ㅏ", "ㄹ", "ㄱ")
        typist.tap(hangulBackSpace)
        assertEquals("달", typist.text)
        setUp()
        type("ㅇ", "ㅗ", "ㅏ")
        typist.tap(hangulBackSpace)
        assertEquals("오", typist.text)
    }

    @Test
    fun backspaceDeletesSelection() {
        typist = Typist(document = FakeDocument("한글"))
        typist.document.selectionStart = 0
        typist.tap(hangulBackSpace)
        assertEquals("", typist.text)
    }

    @Test
    fun blankKeyTypesNothingAndReleasesShift() {
        typist.tap(shift)
        typist.tap(blank)
        assertEquals("", typist.text)
        assertEquals(false, typist.context.isShifted)
    }
}
