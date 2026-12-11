package kim.hoie.keyboards.keyboard.keys

import kim.hoie.keyboards.keyboard.keysets.longEnglishKeySet
import kim.hoie.keyboards.keyboard.keysets.longKoreanKeySet
import kim.hoie.keyboards.keyboard.keysets.longNumbersKeySet
import kim.hoie.keyboards.keyboard.keysets.longSymbolsKeySet
import kim.hoie.keyboards.keyboard.keysets.shortEnglishKeySet
import kim.hoie.keyboards.keyboard.keysets.shortKoreanKeySet
import kim.hoie.keyboards.keyboard.keysets.shortNumbersKeySet
import kim.hoie.keyboards.keyboard.keysets.shortSymbolsKeySet
import kim.hoie.keyboards.keyboard.keysets.shift
import kim.hoie.keyboards.keyboard.utils.Queue
import kim.hoie.keyboards.keyboard.utils.TextDocument

class TapHistoryElement(
    val timestamp: Double,
    val key: Key,
    val context: KeyInputContext,
) {
    override fun equals(other: Any?): Boolean =
        other is TapHistoryElement && other.timestamp == timestamp

    override fun hashCode(): Int = timestamp.hashCode()
}

class KeyInputContext {
    var isShifted = false
    var isCapsLocked = false
    var isLongHold = false
    var keySetName = KeySetName.ENGLISH
    var lastLetterKeySetName = KeySetName.ENGLISH
    var isSplit = false
    var isPortrait = true
    var tapHistory = Queue<TapHistoryElement>(maxSize = 3)

    fun copy(): KeyInputContext {
        val newContext = KeyInputContext()
        newContext.isShifted = isShifted
        newContext.isCapsLocked = isCapsLocked
        newContext.keySetName = keySetName
        newContext.lastLetterKeySetName = lastLetterKeySetName
        newContext.isSplit = isSplit
        newContext.isPortrait = isPortrait
        newContext.tapHistory = tapHistory.copy()
        return newContext
    }

    fun override(from: PartialKeyInputContext) {
        from.isShifted?.let { isShifted = it }
        from.isCapsLocked?.let { isCapsLocked = it }
        from.keySetName?.let { keySetName = it }
        from.lastLetterKeySetName?.let { lastLetterKeySetName = it }
        from.isPortrait?.let { isPortrait = it }
        from.tapHistory?.let { tapHistory = it }
    }

    fun getDiff(from: KeyInputContext): PartialKeyInputContext = PartialKeyInputContext(
        isShifted = if (from.isShifted != isShifted) isShifted else null,
        isCapsLocked = if (from.isCapsLocked != isCapsLocked) isCapsLocked else null,
        keySetName = if (from.keySetName != keySetName) keySetName else null,
        lastLetterKeySetName =
            if (from.lastLetterKeySetName != lastLetterKeySetName) lastLetterKeySetName else null,
        isPortrait = if (from.isPortrait != isPortrait) isPortrait else null,
        tapHistory = if (from.tapHistory != tapHistory) tapHistory else null,
    )

    fun getKeySet(): List<List<Key>> {
        // Split layout reuses the short (portrait) key sets so that muscle
        // memory is shared between portrait and wide screens.
        val useShort = isPortrait || isSplit
        return when (keySetName) {
            KeySetName.ENGLISH -> if (useShort) shortEnglishKeySet else longEnglishKeySet
            KeySetName.KOREAN -> if (useShort) shortKoreanKeySet else longKoreanKeySet
            KeySetName.SYMBOLS -> if (useShort) shortSymbolsKeySet else longSymbolsKeySet
            KeySetName.NUMBERS -> if (useShort) shortNumbersKeySet else longNumbersKeySet
        }
    }

    fun setKeySet(name: KeySetName) {
        keySetName = name
        if (name == KeySetName.ENGLISH || name == KeySetName.KOREAN) {
            lastLetterKeySetName = name
        }
    }

    /**
     * Records a finger touching [key] and returns a copy of the state as it
     * was, to apply the key's tap to when the finger lifts.
     */
    fun touchDown(key: Key, timestamp: Double): KeyInputContext {
        val contextSnapshot = copy()
        contextSnapshot.tapHistory.clear()
        tapHistory.enqueue(TapHistoryElement(timestamp, key, contextSnapshot))
        val localContext = copy()

        val isShiftKey = key.id == shift.id
        if (!isCapsLocked && !isShiftKey && isShifted) {
            isShifted = false
        }
        return localContext
    }

    /**
     * Applies a tap on [key] to [localContext] (the state when the key was
     * touched, which other fingers may have changed since) and merges the
     * changes the key made into this state.
     */
    fun tap(key: Key, document: TextDocument, localContext: KeyInputContext?) {
        val context = localContext ?: this
        val contextSnapshot = context.copy()
        key.onTap(document, context)
        override(context.getDiff(contextSnapshot))
    }

    fun isDoubleTapped(): Boolean {
        val count = tapHistory.count
        if (count < 2) return false
        val first = tapHistory.peek(count - 2) ?: return false
        val second = tapHistory.peek(count - 1) ?: return false
        if (first.key.id != second.key.id) return false
        return second.timestamp - first.timestamp < 0.5
    }

    fun isShiftedDoubleTapped(): Boolean {
        if (!isDoubleTapped()) return false
        val first = tapHistory.peek(tapHistory.count - 2) ?: return false
        return first.context.isShifted
    }
}

class PartialKeyInputContext(
    val isShifted: Boolean?,
    val isCapsLocked: Boolean?,
    val keySetName: KeySetName?,
    val lastLetterKeySetName: KeySetName?,
    val isPortrait: Boolean?,
    val tapHistory: Queue<TapHistoryElement>?,
)

enum class KeySetName {
    ENGLISH,
    KOREAN,
    SYMBOLS,
    NUMBERS,
}

/** Icons drawn on utility keys (SF Symbols on iOS). */
enum class KeyIcon {
    BACKSPACE,
    SHIFT,
    SHIFT_FILL,
    CAPS_LOCK_FILL,
    RETURN,
}

interface Key {
    val id: String
    val span: Int
    val remountOnTap: Boolean
    val updateButtonImagesOnTap: Boolean
    fun onTap(document: TextDocument, context: KeyInputContext)
    fun getTitle(context: KeyInputContext): String?
    fun getTitleSuperscript(context: KeyInputContext): String?
    fun getImage(context: KeyInputContext): KeyIcon?

    /** ARGB color of the key, or null for the default. */
    fun getBackgroundColor(context: KeyInputContext): Int?
}
