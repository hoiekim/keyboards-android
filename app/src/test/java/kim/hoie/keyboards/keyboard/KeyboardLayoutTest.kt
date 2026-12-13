package kim.hoie.keyboards.keyboard

import kim.hoie.keyboards.keyboard.keys.KeyInputContext
import kim.hoie.keyboards.keyboard.keys.KeySetName
import kim.hoie.keyboards.keyboard.keysets.backSpace
import kim.hoie.keyboards.keyboard.keysets.blank
import kim.hoie.keyboards.keyboard.keysets.changeToKorean
import kim.hoie.keyboards.keyboard.keysets.changeToSymbols
import kim.hoie.keyboards.keyboard.keysets.enter
import kim.hoie.keyboards.keyboard.keysets.longEnglishKeySet
import kim.hoie.keyboards.keyboard.keysets.longEnglishSpace
import kim.hoie.keyboards.keyboard.keysets.shortEnglishKeySet
import kim.hoie.keyboards.keyboard.keysets.shortKoreanKeySet
import kim.hoie.keyboards.keyboard.keysets.shortNumbersKeySet
import kim.hoie.keyboards.keyboard.keysets.shortSymbolsKeySet
import kim.hoie.keyboards.keyboard.keysets.longKoreanKeySet
import kim.hoie.keyboards.keyboard.keysets.longSymbolsKeySet
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test

class KeyboardLayoutTest {
    @Test
    fun allRowsOfAKeySetHaveTheSameWidth() {
        val keySets = listOf(
            shortEnglishKeySet, longEnglishKeySet, shortKoreanKeySet, longKoreanKeySet,
            shortSymbolsKeySet, longSymbolsKeySet, shortNumbersKeySet,
        )
        for (keySet in keySets) {
            val widths = keySet.map { row -> row.sumOf { it.span } }.toSet()
            assertEquals(1, widths.size)
        }
        assertEquals(8, maxNumberOfSpans(shortEnglishKeySet))
        assertEquals(10, maxNumberOfSpans(longEnglishKeySet))
    }

    @Test
    fun picksKeySetForOrientationAndSplit() {
        val context = KeyInputContext()
        context.isPortrait = true
        assertSame(shortEnglishKeySet, context.getKeySet())
        context.isPortrait = false
        assertSame(longEnglishKeySet, context.getKeySet())
        context.isSplit = true
        assertSame(shortEnglishKeySet, context.getKeySet())
        context.setKeySet(KeySetName.NUMBERS)
        assertSame(shortNumbersKeySet, context.getKeySet())
    }

    @Test
    fun slicingShortensSpaceKey() {
        val row = shortEnglishKeySet.last()
        val left = sliceRow(row, 0, 5)
        assertEquals(listOf(changeToSymbols.id, changeToKorean.id, longEnglishSpace.id), left.map { it.id })
        assertEquals(listOf(1, 1, 3), left.map { it.span })
        val right = sliceRow(row, 3, 8)
        assertEquals(listOf(longEnglishSpace.id, enter.id, backSpace.id), right.map { it.id })
        assertEquals(listOf(3, 1, 1), right.map { it.span })
    }

    @Test
    fun slicingReplacesCutKeysWithBlanks() {
        val row = shortNumbersKeySet.first()
        // The "2" key covers columns 2 and 3, so cutting at 3 splits it.
        val left = sliceRow(row, 0, 3)
        assertEquals(blank.id, left.last().id)
        assertEquals(3, left.sumOf { it.span })
        val right = sliceRow(row, 3, 8)
        assertEquals(blank.id, right.first().id)
        assertEquals(5, right.sumOf { it.span })
    }

    @Test
    fun fullSliceKeepsRow() {
        val row = shortEnglishKeySet.first()
        assertEquals(row, sliceRow(row, 0, 8))
    }
}
