package kim.hoie.keyboards.keyboard

import kim.hoie.keyboards.keyboard.keysets.backSpace
import kim.hoie.keyboards.keyboard.keysets.enter
import kim.hoie.keyboards.keyboard.keysets.longEnglishSpace
import kim.hoie.keyboards.keyboard.keysets.longSpace
import kim.hoie.keyboards.keyboard.keysets.shift
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class EnglishKeyTest {
    private val typist = Typist()

    @Test
    fun typesLowercaseLetters() {
        assertEquals("dot", typist.type(*englishKeys("D", "O", "T")).text)
    }

    @Test
    fun doubleTapTypesSecondLetter() {
        typist.doubleTap(english("K"))
        assertEquals("q", typist.text)
        typist.doubleTap(english("B"))
        assertEquals("qv", typist.text)
        typist.doubleTap(english("W"))
        assertEquals("qvwh", typist.text)
    }

    @Test
    fun shiftCapitalizesOneLetter() {
        typist.tap(shift)
        assertTrue(typist.context.isShifted)
        typist.type(*englishKeys("H", "I"))
        assertEquals("Hi", typist.text)
        assertFalse(typist.context.isShifted)
    }

    @Test
    fun shiftedDoubleTapCapitalizesSecondLetter() {
        typist.tap(shift).doubleTap(english("K"))
        assertEquals("Q", typist.text)
        typist.tap(shift).doubleTap(english("W"))
        assertEquals("QWh", typist.text)
    }

    @Test
    fun doubleTapOnShiftLocksCaps() {
        typist.doubleTap(shift)
        assertTrue(typist.context.isCapsLocked)
        typist.type(*englishKeys("O", "K"))
        assertEquals("OK", typist.text)
        typist.tap(shift)
        assertFalse(typist.context.isCapsLocked)
        assertFalse(typist.context.isShifted)
        typist.type(*englishKeys("O"))
        assertEquals("OKo", typist.text)
    }

    @Test
    fun shiftTogglesOff() {
        typist.tap(shift).tap(shift)
        assertFalse(typist.context.isShifted)
    }

    @Test
    fun spaceCompletesContractions() {
        typist.type(*englishKeys("D", "O", "N", "T"), longEnglishSpace)
        assertEquals("don't ", typist.text)
        typist.tap(shift).type(*englishKeys("I", "M"), longEnglishSpace)
        assertEquals("don't I'm ", typist.text)
    }

    @Test
    fun spaceLeavesOtherWordsAlone() {
        typist.type(*englishKeys("D", "O", "T"), longEnglishSpace)
        assertEquals("dot ", typist.text)
    }

    @Test
    fun doubleSpaceTypesPeriod() {
        typist.type(*englishKeys("H", "I")).doubleTap(longEnglishSpace)
        assertEquals("hi. ", typist.text)
        typist.type(*englishKeys("O")).doubleTap(longSpace)
        assertEquals("hi. o. ", typist.text)
    }

    @Test
    fun enterTypesLineBreak() {
        typist.type(*englishKeys("H", "I"), enter)
        assertEquals("hi\n", typist.text)
    }

    @Test
    fun backspaceDeletesCharacters() {
        val typist = Typist(document = FakeDocument("hi 😀"))
        typist.tap(backSpace)
        assertEquals("hi ", typist.text)
        typist.tap(backSpace)
        assertEquals("hi", typist.text)
    }
}
