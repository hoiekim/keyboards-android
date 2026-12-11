package kim.hoie.keyboards

import android.app.Activity
import android.content.ComponentName
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import kim.hoie.keyboards.keyboard.KeyboardService

/** Explains how to turn on the keyboard, and offers a field to try it. */
class MainActivity : Activity() {
    private lateinit var status: TextView
    private lateinit var testArea: EditText

    private val inputMethodManager get() = getSystemService(InputMethodManager::class.java)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        status = findViewById(R.id.status)
        testArea = findViewById(R.id.test_area)

        findViewById<Button>(R.id.open_settings).setOnClickListener {
            startActivity(Intent(Settings.ACTION_INPUT_METHOD_SETTINGS))
        }
        findViewById<Button>(R.id.choose_keyboard).setOnClickListener {
            inputMethodManager.showInputMethodPicker()
        }
    }

    override fun onResume() {
        super.onResume()
        updateStatus()
        testArea.requestFocus()
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        // The keyboard picker is a dialog over this activity
        if (hasFocus) updateStatus()
    }

    private fun updateStatus() {
        val component = ComponentName(this, KeyboardService::class.java)
        val isEnabled = inputMethodManager.enabledInputMethodList.any {
            it.component == component
        }
        val selected = Settings.Secure.getString(
            contentResolver,
            Settings.Secure.DEFAULT_INPUT_METHOD,
        )
        val isSelected = selected?.let { ComponentName.unflattenFromString(it) } == component
        status.setText(
            when {
                !isEnabled -> R.string.status_not_enabled
                !isSelected -> R.string.status_not_selected
                else -> R.string.status_ready
            },
        )
    }
}
