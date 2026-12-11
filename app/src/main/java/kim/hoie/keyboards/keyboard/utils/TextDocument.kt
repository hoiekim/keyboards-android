package kim.hoie.keyboards.keyboard.utils

/**
 * The text field the keyboard is typing into. Mirrors the parts of iOS's
 * UITextDocumentProxy that the keys use.
 */
interface TextDocument {
    /** Text before the cursor (or before the selection), or null if unknown. */
    val documentContextBeforeInput: String?

    /** The selected text, or null/empty when nothing is selected. */
    val selectedText: String?

    fun insertText(text: String)

    /** Deletes the selection, or the character before the cursor. */
    fun deleteBackward()

    /** Moves the cursor by [offset] characters. */
    fun adjustTextPosition(offset: Int)

    /**
     * Presses return: runs the field's action (search, send, ...) when it has
     * one, otherwise inserts a line break.
     */
    fun insertReturn() = insertText("\n")
}
