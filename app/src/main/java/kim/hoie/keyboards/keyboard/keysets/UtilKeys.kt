package kim.hoie.keyboards.keyboard.keysets

import kim.hoie.keyboards.keyboard.keys.KeyIcon
import kim.hoie.keyboards.keyboard.keys.KeySetName
import kim.hoie.keyboards.keyboard.keys.OnTapUtilKey
import kim.hoie.keyboards.keyboard.keys.UtilKey
import kim.hoie.keyboards.keyboard.utils.CLEAR

val backSpace = UtilKey(
    id = "backSpace",
    defaultImage = KeyIcon.BACKSPACE,
    onTap = { document, _ -> document.deleteBackward() },
)

val shift = UtilKey(
    id = "shift",
    updateButtonImagesOnTap = true,
    defaultImage = KeyIcon.SHIFT,
    imageOnShift = KeyIcon.SHIFT_FILL,
    imageOnCapsLock = KeyIcon.CAPS_LOCK_FILL,
    onTap = { _, context ->
        if (context.isDoubleTapped()) {
            context.isCapsLocked = true
        } else if (context.isCapsLocked) {
            context.isCapsLocked = false
            context.isShifted = false
        } else {
            context.isShifted = !context.isShifted
        }
    },
)

val onTapSpace: OnTapUtilKey = { document, context ->
    if (context.isDoubleTapped()) {
        document.deleteBackward()
        document.insertText(". ")
    } else {
        document.insertText(" ")
    }
}

val longSpace = UtilKey(id = "longSpace", span = 4, onTap = onTapSpace)

val tinySpace = UtilKey(id = "tinySpace", span = 1, onTap = onTapSpace)

val shortSpace = UtilKey(id = "shortSpace", span = 2, onTap = onTapSpace)

val enter = UtilKey(
    id = "enter",
    defaultImage = KeyIcon.RETURN,
    onTap = { document, _ -> document.insertReturn() },
)

val changeToSymbols = UtilKey(
    id = "changeToSymbol",
    remountOnTap = true,
    title = "$1",
    onTap = { _, context -> context.setKeySet(KeySetName.SYMBOLS) },
)

/**
 * Opens the number pad. In letter layouts it is reached by swiping up
 * from the [changeToSymbols] key; in the symbols layout it is a regular key.
 */
val changeToNumbers = UtilKey(
    id = "changeToNumbers",
    remountOnTap = true,
    title = "123",
    onTap = { _, context -> context.setKeySet(KeySetName.NUMBERS) },
)

/** Goes from the number pad back to the symbols layout. */
val changeToSymbolsFromNumbers = UtilKey(
    id = "changeToSymbolsFromNumbers",
    remountOnTap = true,
    title = "#+",
    onTap = { _, context -> context.setKeySet(KeySetName.SYMBOLS) },
)

/** Returns to whichever letter layout (English or Korean) was used last. */
val changeToLastLetters = UtilKey(
    id = "changeToLastLetters",
    remountOnTap = true,
    getTitle = { context ->
        if (context.lastLetterKeySetName == KeySetName.KOREAN) "가" else "A"
    },
    onTap = { _, context -> context.setKeySet(context.lastLetterKeySetName) },
)

val changeToEnglish = UtilKey(
    id = "changeToEnglish",
    remountOnTap = true,
    title = "A",
    onTap = { _, context -> context.setKeySet(KeySetName.ENGLISH) },
)

val changeToKorean = UtilKey(
    id = "changeToKorean",
    remountOnTap = true,
    title = "가",
    onTap = { _, context -> context.setKeySet(KeySetName.KOREAN) },
)

val blank = UtilKey(
    id = "blank",
    backgroundColor = CLEAR,
    onTap = { _, _ -> },
)
