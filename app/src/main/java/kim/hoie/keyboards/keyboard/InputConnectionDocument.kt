package kim.hoie.keyboards.keyboard

import android.text.InputType
import android.view.KeyEvent
import android.view.inputmethod.EditorInfo
import kim.hoie.keyboards.keyboard.utils.TextDocument
import kim.hoie.keyboards.keyboard.utils.lengthOfFirstCharacters
import kim.hoie.keyboards.keyboard.utils.lengthOfLastCharacters
import kotlin.math.abs

/** How much text before the cursor the keys get to see. */
private const val CONTEXT_LENGTH = 100

/**
 * [TextDocument] backed by the input connection of the focused text field.
 */
class InputConnectionDocument(private val service: KeyboardService) : TextDocument {
    private val inputConnection get() = service.currentInputConnection

    private val editorInfo: EditorInfo? get() = service.currentInputEditorInfo

    /**
     * Fields like terminals don't support reading and editing text, and
     * expect key events instead.
     */
    private val isRawKeyField: Boolean
        get() = (editorInfo?.inputType ?: InputType.TYPE_NULL) == InputType.TYPE_NULL

    override val documentContextBeforeInput: String?
        get() {
            if (isRawKeyField) return null
            return inputConnection?.getTextBeforeCursor(CONTEXT_LENGTH, 0)?.toString()
        }

    override val selectedText: String?
        get() {
            if (isRawKeyField) return null
            return inputConnection?.getSelectedText(0)?.toString()
        }

    override fun insertText(text: String) {
        val inputConnection = inputConnection ?: return
        if (isRawKeyField) {
            text.forEach { service.sendKeyChar(it) }
            return
        }
        inputConnection.commitText(text, 1)
    }

    override fun deleteBackward() {
        val inputConnection = inputConnection ?: return
        if (isRawKeyField) {
            service.sendDownUpKeyEvents(KeyEvent.KEYCODE_DEL)
            return
        }
        val selected = inputConnection.getSelectedText(0)
        if (!selected.isNullOrEmpty()) {
            inputConnection.commitText("", 1)
            return
        }
        val before = inputConnection.getTextBeforeCursor(CONTEXT_LENGTH, 0)
        if (before.isNullOrEmpty()) {
            // Let the app handle it, e.g. to remove a recipient chip
            service.sendDownUpKeyEvents(KeyEvent.KEYCODE_DEL)
            return
        }
        inputConnection.deleteSurroundingText(lengthOfLastCharacters(before, 1), 0)
    }

    override fun adjustTextPosition(offset: Int) {
        if (offset == 0) return
        val inputConnection = inputConnection ?: return
        val start = service.selectionStart
        val end = service.selectionEnd
        if (isRawKeyField || start < 0 || end < 0) {
            val keyCode = if (offset < 0) KeyEvent.KEYCODE_DPAD_LEFT else KeyEvent.KEYCODE_DPAD_RIGHT
            repeat(abs(offset)) { service.sendDownUpKeyEvents(keyCode) }
            return
        }
        // Characters can take more than one UTF-16 unit, e.g. emoji
        val maxLength = abs(offset) * 8
        val newPosition = if (offset < 0) {
            val before = inputConnection.getTextBeforeCursor(maxLength, 0) ?: return
            minOf(start, end) - lengthOfLastCharacters(before, abs(offset))
        } else {
            val after = inputConnection.getTextAfterCursor(maxLength, 0) ?: return
            maxOf(start, end) + lengthOfFirstCharacters(after, offset)
        }
        inputConnection.setSelection(newPosition, newPosition)
        // Selection updates from the app arrive later; keep moving from here
        service.selectionStart = newPosition
        service.selectionEnd = newPosition
    }

    override fun insertReturn() {
        val editorInfo = editorInfo
        if (editorInfo != null && !isRawKeyField) {
            val action = editorInfo.imeOptions and EditorInfo.IME_MASK_ACTION
            val noEnterAction = editorInfo.imeOptions and EditorInfo.IME_FLAG_NO_ENTER_ACTION != 0
            val hasAction = action != EditorInfo.IME_ACTION_NONE &&
                action != EditorInfo.IME_ACTION_UNSPECIFIED
            if (hasAction && !noEnterAction) {
                inputConnection?.performEditorAction(action)
                return
            }
        }
        insertText("\n")
    }

    fun beginBatchEdit() {
        if (!isRawKeyField) inputConnection?.beginBatchEdit()
    }

    fun endBatchEdit() {
        if (!isRawKeyField) inputConnection?.endBatchEdit()
    }
}
