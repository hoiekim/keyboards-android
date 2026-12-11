package kim.hoie.keyboards.keyboard

import kim.hoie.keyboards.keyboard.utils.Queue
import kim.hoie.keyboards.keyboard.utils.characterCount
import kim.hoie.keyboards.keyboard.utils.lastCharacter
import kim.hoie.keyboards.keyboard.utils.lengthOfFirstCharacters
import kim.hoie.keyboards.keyboard.utils.lengthOfLastCharacters
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class UtilsTest {
    private val smile = "😀"

    @Test
    fun findsLastCharacter() {
        assertNull(lastCharacter(""))
        assertNull(lastCharacter(null))
        assertEquals("b", lastCharacter("ab"))
        assertEquals(smile, lastCharacter("a$smile"))
        assertEquals("한", lastCharacter("가한"))
    }

    @Test
    fun measuresCharacters() {
        assertEquals(3, characterCount("a${smile}b"))
        assertEquals(3, lengthOfLastCharacters("ab$smile", 2))
        assertEquals(4, lengthOfLastCharacters("ab$smile", 5))
        assertEquals(3, lengthOfFirstCharacters("${smile}ab", 2))
        assertEquals(4, lengthOfFirstCharacters("${smile}ab", 9))
    }

    @Test
    fun queueDropsOldest() {
        val queue = Queue<Int>(maxSize = 3)
        listOf(1, 2, 3, 4).forEach { queue.enqueue(it) }
        assertEquals(3, queue.count)
        assertEquals(2, queue.peek(0))
        assertEquals(4, queue.peek(-1))
        assertNull(queue.peek(3))
        assertEquals(queue, queue.copy())
    }
}
