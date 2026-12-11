package kim.hoie.keyboards.keyboard.keys

import kim.hoie.keyboards.keyboard.utils.CUSTOM_GRAY_2
import kim.hoie.keyboards.keyboard.utils.TextDocument
import kim.hoie.keyboards.keyboard.utils.lastCharacter

class EnglishKey(
    val first: String,
    val second: String? = null,
    private val backgroundColor: Int? = null,
) : Key {
    override val id: String = "EnglishKey_" + if (second == null) first else "${first}_$second"
    override val span: Int = 1
    override val remountOnTap = false
    override val updateButtonImagesOnTap = false

    override fun getTitle(context: KeyInputContext): String =
        if (context.isShifted || context.isCapsLocked) first.uppercase() else first.lowercase()

    override fun getTitleSuperscript(context: KeyInputContext): String? {
        val second = second ?: return null
        return if (context.isShifted || context.isCapsLocked) second.uppercase() else second.lowercase()
    }

    override fun getImage(context: KeyInputContext): KeyIcon? = null

    override fun getBackgroundColor(context: KeyInputContext): Int = backgroundColor ?: CUSTOM_GRAY_2

    override fun onTap(document: TextDocument, context: KeyInputContext) {
        val keyValue = getKeyValue(document, context)
        when {
            context.isCapsLocked -> document.insertText(keyValue.uppercase())
            context.isShifted || context.isShiftedDoubleTapped() ->
                document.insertText(capitalized(keyValue))
            else -> document.insertText(keyValue.lowercase())
        }
    }

    private fun getKeyValue(document: TextDocument, context: KeyInputContext): String {
        val second = second ?: return first
        if (!context.isDoubleTapped()) return first
        val last = lastCharacter(document.documentContextBeforeInput)
        if (last != null && last.lowercase() == first.lowercase()) {
            document.deleteBackward()
        }
        return second
    }
}

/** "WH" -> "Wh", like Swift's String.capitalized for a single word. */
private fun capitalized(string: String): String =
    string.lowercase().replaceFirstChar { it.uppercaseChar() }
