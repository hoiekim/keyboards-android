package kim.hoie.keyboards.keyboard

import kim.hoie.keyboards.keyboard.keys.Key
import kim.hoie.keyboards.keyboard.keys.UtilKey
import kim.hoie.keyboards.keyboard.keysets.blank
import kotlin.math.max
import kotlin.math.min

/** Width of the widest row of a key set, in spans. */
fun maxNumberOfSpans(keySet: List<List<Key>>): Int =
    keySet.maxOfOrNull { row -> row.sumOf { it.span } } ?: 0

/**
 * Returns the keys covering span columns `from until to` of a row. A
 * utility key cut by the range (e.g. space) is shortened; any other cut
 * key is replaced by an empty placeholder to keep the columns aligned.
 */
fun sliceRow(row: List<Key>, from: Int, to: Int): List<Key> {
    val keys = ArrayList<Key>()
    var start = 0
    for (key in row) {
        val end = start + key.span
        val overlap = min(end, to) - max(start, from)
        if (overlap == key.span) {
            keys.add(key)
        } else if (overlap > 0) {
            keys.add(if (key is UtilKey) key.withSpan(overlap) else blank.withSpan(overlap))
        }
        start = end
    }
    return keys
}
