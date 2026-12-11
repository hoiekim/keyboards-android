package kim.hoie.keyboards.keyboard

import kim.hoie.keyboards.keyboard.keys.KeySetName
import kim.hoie.keyboards.keyboard.keysets.changeToLastLetters
import kim.hoie.keyboards.keyboard.keysets.changeToNumbers
import kim.hoie.keyboards.keyboard.keysets.changeToSymbols
import kim.hoie.keyboards.keyboard.keysets.changeToSymbolsFromNumbers
import kim.hoie.keyboards.keyboard.keysets.tinySpace
import org.junit.Assert.assertEquals
import org.junit.Test

class SymbolKeyTest {
    private val typist = Typist()

    @Test
    fun typesSymbols() {
        typist.type(symbol("#"), symbol("("), symbol("\""), symbol("@"))
        assertEquals("#(\"@", typist.text)
    }

    @Test
    fun repeatedSymbolsAreNotDoubleTaps() {
        typist.doubleTap(symbol("!"))
        assertEquals("!!", typist.text)
    }

    @Test
    fun typesNumbers() {
        typist.type(symbol("1"), symbol("0"), tinySpace, symbol("9"), symbol("."), symbol("5"))
        assertEquals("10 9.5", typist.text)
    }

    @Test
    fun switchesLayouts() {
        val context = typist.context
        typist.tap(changeToSymbols)
        assertEquals(KeySetName.SYMBOLS, context.keySetName)
        typist.tap(changeToNumbers)
        assertEquals(KeySetName.NUMBERS, context.keySetName)
        typist.tap(changeToSymbolsFromNumbers)
        assertEquals(KeySetName.SYMBOLS, context.keySetName)
        typist.tap(changeToLastLetters)
        assertEquals(KeySetName.ENGLISH, context.keySetName)
    }

    @Test
    fun returnsToLastLetterLayout() {
        val context = typist.context
        context.setKeySet(KeySetName.KOREAN)
        typist.tap(changeToSymbols)
        assertEquals("가", changeToLastLetters.getTitle(context))
        typist.tap(changeToLastLetters)
        assertEquals(KeySetName.KOREAN, context.keySetName)
    }
}
