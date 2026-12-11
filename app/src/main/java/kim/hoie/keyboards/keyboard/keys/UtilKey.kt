package kim.hoie.keyboards.keyboard.keys

import kim.hoie.keyboards.keyboard.utils.CUSTOM_GRAY_1
import kim.hoie.keyboards.keyboard.utils.TextDocument

typealias OnTapUtilKey = (document: TextDocument, context: KeyInputContext) -> Unit

class UtilKey(
    id: String,
    override val span: Int = 1,
    override val remountOnTap: Boolean = false,
    override val updateButtonImagesOnTap: Boolean = false,
    val title: String? = null,
    private val defaultImage: KeyIcon? = null,
    private val imageOnShift: KeyIcon? = null,
    private val imageOnCapsLock: KeyIcon? = null,
    private val backgroundColor: Int? = null,
    private val getTitle: ((KeyInputContext) -> String?)? = null,
    private val onTap: OnTapUtilKey,
) : Key {
    override val id: String = if (id.startsWith("UtilKey_")) id else "UtilKey_$id"

    /**
     * Returns a copy of this key with a different span. The copy keeps the
     * same id so that it behaves exactly like the original key (e.g. space
     * keys split into two halves in the split layout).
     */
    fun withSpan(span: Int): UtilKey = UtilKey(
        id = id,
        span = span,
        remountOnTap = remountOnTap,
        updateButtonImagesOnTap = updateButtonImagesOnTap,
        title = title,
        defaultImage = defaultImage,
        imageOnShift = imageOnShift,
        imageOnCapsLock = imageOnCapsLock,
        backgroundColor = backgroundColor,
        getTitle = getTitle,
        onTap = onTap,
    )

    override fun getTitle(context: KeyInputContext): String? {
        getTitle?.let { return it(context) }
        return title
    }

    override fun getTitleSuperscript(context: KeyInputContext): String? = null

    override fun getImage(context: KeyInputContext): KeyIcon? = when {
        context.isCapsLocked -> imageOnCapsLock ?: defaultImage
        context.isShifted -> imageOnShift ?: defaultImage
        else -> defaultImage
    }

    override fun getBackgroundColor(context: KeyInputContext): Int? =
        backgroundColor ?: CUSTOM_GRAY_1

    override fun onTap(document: TextDocument, context: KeyInputContext) {
        onTap.invoke(document, context)
    }
}
