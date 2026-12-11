package kim.hoie.keyboards.keyboard

import android.graphics.RectF
import kim.hoie.keyboards.keyboard.keys.Key
import kim.hoie.keyboards.keyboard.keys.KeyInputContext
import kim.hoie.keyboards.keyboard.utils.TextDocument

/** A key on screen: where it is, and its state while being touched. */
class KeyButton(val key: Key, private val globalContext: KeyInputContext) {
    /** The touch area. The visible key is drawn inset from it. */
    val frame = RectF()

    var isHighlighted = false

    /** Clears the tap highlight; scheduled when the key is touched. */
    var unhighlight: Runnable? = null

    /**
     * The keyboard state when this key was touched. A tap is applied to it
     * rather than to the current state, which other fingers may have changed
     * since (e.g. by releasing shift).
     */
    private var localContext: KeyInputContext? = null

    fun setLocalContext(context: KeyInputContext) {
        localContext = context
    }

    fun onTap(document: TextDocument) {
        globalContext.tap(key, document, localContext)
        localContext = null
    }
}
