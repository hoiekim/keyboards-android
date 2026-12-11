package kim.hoie.keyboards.keyboard.utils

import java.text.BreakIterator

// Colors are plain ARGB ints so that the key logic does not depend on the
// Android framework and can be unit tested on the JVM.
const val DARK_BACKGROUND = 0xFF2B2B2B.toInt()
const val LIGHT_BACKGROUND = 0xFFD1D1D1.toInt()
const val CUSTOM_GRAY_1 = 0xFF404040.toInt()
const val CUSTOM_GRAY_2 = 0xFF595959.toInt()
const val CUSTOM_GRAY_3 = 0xFF666666.toInt()
const val CUSTOM_GRAY_4 = 0xFF737373.toInt()
const val CLEAR = 0x00000000
const val INDIGO_LIGHT = 0xFF5856D6.toInt()
const val INDIGO_DARK = 0xFF5E5CE6.toInt()

/**
 * Returns the last user-perceived character (grapheme cluster) of [text],
 * e.g. a whole emoji, or null when [text] is empty.
 */
fun lastCharacter(text: CharSequence?): String? {
    if (text.isNullOrEmpty()) return null
    val string = text.toString()
    val iterator = BreakIterator.getCharacterInstance()
    iterator.setText(string)
    val end = iterator.last()
    val start = iterator.previous()
    if (start == BreakIterator.DONE) return string
    return string.substring(start, end)
}

/** Number of user-perceived characters (grapheme clusters) in [text]. */
fun characterCount(text: CharSequence): Int {
    val iterator = BreakIterator.getCharacterInstance()
    iterator.setText(text.toString())
    var count = 0
    while (iterator.next() != BreakIterator.DONE) count++
    return count
}

/**
 * Number of UTF-16 units taken by the last [count] characters of [text], or by
 * all of it when it has fewer.
 */
fun lengthOfLastCharacters(text: CharSequence, count: Int): Int {
    val string = text.toString()
    val iterator = BreakIterator.getCharacterInstance()
    iterator.setText(string)
    var position = iterator.last()
    repeat(count) {
        val previous = iterator.previous()
        if (previous == BreakIterator.DONE) return string.length
        position = previous
    }
    return string.length - position
}

/**
 * Number of UTF-16 units taken by the first [count] characters of [text], or
 * by all of it when it has fewer.
 */
fun lengthOfFirstCharacters(text: CharSequence, count: Int): Int {
    val string = text.toString()
    val iterator = BreakIterator.getCharacterInstance()
    iterator.setText(string)
    var position = iterator.first()
    repeat(count) {
        val next = iterator.next()
        if (next == BreakIterator.DONE) return string.length
        position = next
    }
    return position
}

class Queue<T>(private val maxSize: Int) {
    private val elements = ArrayList<T>()

    val isEmpty: Boolean get() = elements.isEmpty()

    val isFull: Boolean get() = elements.size == maxSize

    val count: Int get() = elements.size

    fun enqueue(element: T) {
        // Remove the oldest element if the queue is full
        if (isFull) dequeue()
        elements.add(element)
    }

    fun dequeue(): T? = if (isEmpty) null else elements.removeAt(0)

    /** Negative indexes count from the end: -1 is the newest element. */
    fun peek(index: Int): T? {
        if (elements.size < index + 1) return null
        return if (index < 0) elements.getOrNull(elements.size + index) else elements[index]
    }

    fun copy(): Queue<T> {
        val newQueue = Queue<T>(maxSize)
        elements.forEach { newQueue.enqueue(it) }
        return newQueue
    }

    fun clear() = elements.clear()

    override fun equals(other: Any?): Boolean = other is Queue<*> && other.elements == elements

    override fun hashCode(): Int = elements.hashCode()
}
