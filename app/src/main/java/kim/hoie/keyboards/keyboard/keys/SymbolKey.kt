package kim.hoie.keyboards.keyboard.keys

import kim.hoie.keyboards.keyboard.utils.CUSTOM_GRAY_2
import kim.hoie.keyboards.keyboard.utils.TextDocument
import kim.hoie.keyboards.keyboard.utils.lastCharacter

class SymbolKey(
    val first: String,
    val second: String? = null,
    val third: String? = null,
    override val span: Int = 1,
    private val backgroundColor: Int? = null,
) : Key {
    override val id: String = "SymbolKey_" + listOfNotNull(first, second, third).joinToString("_")
    override val remountOnTap = false
    override val updateButtonImagesOnTap = false

    override fun getTitle(context: KeyInputContext): String {
        if (third != null && (context.isShifted || context.isCapsLocked)) return third
        return listOfNotNull(first, second).joinToString(" ")
    }

    override fun getTitleSuperscript(context: KeyInputContext): String? = null

    override fun getImage(context: KeyInputContext): KeyIcon? = null

    override fun getBackgroundColor(context: KeyInputContext): Int = backgroundColor ?: CUSTOM_GRAY_2

    override fun onTap(document: TextDocument, context: KeyInputContext) {
        document.insertText(getKeyValue(document, context))
    }

    private fun getKeyValue(document: TextDocument, context: KeyInputContext): String {
        val isShifted =
            context.isShifted || context.isCapsLocked || context.isShiftedDoubleTapped()
        if (third != null && isShifted) return third
        val second = second ?: return first
        if (!context.isDoubleTapped()) return first
        val last = lastCharacter(document.documentContextBeforeInput)
        if (last != null && last == first) document.deleteBackward()
        document.deleteBackward()
        return second
    }
}
