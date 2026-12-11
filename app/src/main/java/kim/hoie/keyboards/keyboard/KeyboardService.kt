package kim.hoie.keyboards.keyboard

import android.content.res.Configuration
import android.inputmethodservice.InputMethodService
import android.os.Build
import android.text.InputType
import android.view.View
import android.view.WindowInsetsController
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import kim.hoie.keyboards.keyboard.keys.HangulComposition
import kim.hoie.keyboards.keyboard.keys.KeyInputContext
import kim.hoie.keyboards.keyboard.keys.KeySetName
import kim.hoie.keyboards.keyboard.utils.DARK_BACKGROUND
import kim.hoie.keyboards.keyboard.utils.LIGHT_BACKGROUND

/**
 * The input method. Holds the keyboard state, which outlives the keyboard
 * view: Android recreates the view on configuration changes like rotation.
 */
class KeyboardService : InputMethodService() {
    val keyInputContext = KeyInputContext()
    val document = InputConnectionDocument(this)
    private var keyboardView: KeyboardView? = null

    /** The selection in the current field, or -1 when unknown. */
    var selectionStart = -1
    var selectionEnd = -1

    /** Whether the number pad was opened because the field takes numbers. */
    private var openedNumbersForField = false

    val isDarkMode: Boolean
        get() = resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK ==
            Configuration.UI_MODE_NIGHT_YES

    override fun onCreateInputView(): View {
        val view = KeyboardView(this)
        keyboardView = view
        return view
    }

    /** Never take over the whole screen, not even in landscape. */
    override fun onEvaluateFullscreenMode(): Boolean = false

    override fun onStartInputView(editorInfo: EditorInfo, restarting: Boolean) {
        super.onStartInputView(editorInfo, restarting)
        selectionStart = editorInfo.initialSelStart
        selectionEnd = editorInfo.initialSelEnd
        if (!restarting) {
            // Don't combine the first letter typed in a field with its text
            HangulComposition.isComposing = false
            applyFieldType(editorInfo)
        }
        updateNavigationBar()
        keyboardView?.onStartInput()
    }

    override fun onFinishInputView(finishingInput: Boolean) {
        keyboardView?.cancelTouches()
        super.onFinishInputView(finishingInput)
    }

    override fun onUpdateSelection(
        oldSelStart: Int,
        oldSelEnd: Int,
        newSelStart: Int,
        newSelEnd: Int,
        candidatesStart: Int,
        candidatesEnd: Int,
    ) {
        super.onUpdateSelection(
            oldSelStart, oldSelEnd, newSelStart, newSelEnd, candidatesStart, candidatesEnd,
        )
        selectionStart = newSelStart
        selectionEnd = newSelEnd
    }

    /**
     * Opens the number pad for fields that only take numbers, like iOS does
     * with its own number pad, and goes back to letters afterwards.
     */
    private fun applyFieldType(editorInfo: EditorInfo) {
        val inputClass = editorInfo.inputType and InputType.TYPE_MASK_CLASS
        val isNumberField = inputClass == InputType.TYPE_CLASS_NUMBER ||
            inputClass == InputType.TYPE_CLASS_PHONE ||
            inputClass == InputType.TYPE_CLASS_DATETIME
        if (isNumberField) {
            if (keyInputContext.keySetName != KeySetName.NUMBERS) {
                keyInputContext.setKeySet(KeySetName.NUMBERS)
                openedNumbersForField = true
            }
        } else if (openedNumbersForField) {
            keyInputContext.setKeySet(keyInputContext.lastLetterKeySetName)
            openedNumbersForField = false
        }
    }

    /** Whether to capitalize automatically at the start of sentences. */
    val allowsAutoCapitalization: Boolean
        get() {
            val inputType = currentInputEditorInfo?.inputType ?: return false
            if (inputType and InputType.TYPE_MASK_CLASS != InputType.TYPE_CLASS_TEXT) return false
            return when (inputType and InputType.TYPE_MASK_VARIATION) {
                InputType.TYPE_TEXT_VARIATION_PASSWORD,
                InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD,
                InputType.TYPE_TEXT_VARIATION_WEB_PASSWORD,
                InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS,
                InputType.TYPE_TEXT_VARIATION_WEB_EMAIL_ADDRESS,
                InputType.TYPE_TEXT_VARIATION_URI,
                -> false
                else -> true
            }
        }

    /**
     * Colors the navigation bar like the keyboard. Android 15 no longer lets
     * apps color it, and picks the button colors itself.
     */
    @Suppress("DEPRECATION")
    private fun updateNavigationBar() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.VANILLA_ICE_CREAM) return
        val window = window?.window ?: return
        window.navigationBarColor = if (isDarkMode) DARK_BACKGROUND else LIGHT_BACKGROUND
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            window.insetsController?.setSystemBarsAppearance(
                if (isDarkMode) 0 else WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS,
                WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS,
            )
        } else {
            val flags = window.decorView.systemUiVisibility
            window.decorView.systemUiVisibility = if (isDarkMode) {
                flags and View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR.inv()
            } else {
                flags or View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR
            }
        }
    }

    fun hideKeyboard() {
        requestHideSelf(0)
    }

    /** Shows the system list of keyboards to switch to. */
    fun showKeyboardList() {
        val inputMethodManager = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
        inputMethodManager.showInputMethodPicker()
    }
}
