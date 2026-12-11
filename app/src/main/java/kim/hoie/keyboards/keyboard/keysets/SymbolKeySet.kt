package kim.hoie.keyboards.keyboard.keysets

import kim.hoie.keyboards.keyboard.keys.Key
import kim.hoie.keyboards.keyboard.keys.SymbolKey
import kim.hoie.keyboards.keyboard.utils.CUSTOM_GRAY_4

// Symbols layout
//
// Opened by tapping the symbols key. Every symbol is available without
// shift; the layout has no shift key.

private val hash = SymbolKey(first = "#")
private val ampersand = SymbolKey(first = "&")
private val plus = SymbolKey(first = "+")
private val minus = SymbolKey(first = "-")
private val slash = SymbolKey(first = "/")
private val asterisk = SymbolKey(first = "*")
private val dollar = SymbolKey(first = "$")
private val question = SymbolKey(first = "?")

private val leftParen = SymbolKey(first = "(")
private val rightParen = SymbolKey(first = ")")
private val lessThan = SymbolKey(first = "<")
private val greaterThan = SymbolKey(first = ">")
private val backtick = SymbolKey(first = "`")
private val apostrophe = SymbolKey(first = "'")
private val quote = SymbolKey(first = "\"")
private val exclamation = SymbolKey(first = "!")

private val colon = SymbolKey(first = ":")
private val semicolon = SymbolKey(first = ";")
private val percent = SymbolKey(first = "%")
private val equal = SymbolKey(first = "=")
private val underDash = SymbolKey(first = "_")
private val comma = SymbolKey(first = ",")
private val period = SymbolKey(first = ".")
private val at = SymbolKey(first = "@")

val shortSymbolsKeySet: List<List<Key>> = listOf(
    listOf(hash, ampersand, plus, minus, slash, asterisk, dollar, question),
    listOf(leftParen, rightParen, lessThan, greaterThan, backtick, apostrophe, quote, exclamation),
    listOf(colon, semicolon, percent, equal, underDash, comma, period, at),
    listOf(changeToLastLetters, changeToNumbers, longSpace, enter, backSpace),
)

val longSymbolsKeySet: List<List<Key>> = listOf(
    listOf(
        hash, ampersand, plus, minus, slash, asterisk, dollar, question,
        changeToLastLetters, changeToNumbers,
    ),
    listOf(
        leftParen, rightParen, lessThan, greaterThan, backtick, apostrophe, quote, exclamation,
        enter, backSpace,
    ),
    listOf(colon, semicolon, percent, equal, underDash, comma, period, at, shortSpace),
)

// Numbers layout
//
// Opened by swiping up from the symbols key (or tapping "123" in the
// symbols layout). Number keys are double width, in phone keypad order.

private fun numberKey(digit: String) =
    SymbolKey(first = digit, span = 2, backgroundColor = CUSTOM_GRAY_4)

private val n0 = numberKey("0")
private val n1 = numberKey("1")
private val n2 = numberKey("2")
private val n3 = numberKey("3")
private val n4 = numberKey("4")
private val n5 = numberKey("5")
private val n6 = numberKey("6")
private val n7 = numberKey("7")
private val n8 = numberKey("8")
private val n9 = numberKey("9")

private val pipe = SymbolKey(first = "|")
private val tilde = SymbolKey(first = "~")

val shortNumbersKeySet: List<List<Key>> = listOf(
    listOf(dollar, n1, n2, n3, question),
    listOf(pipe, n4, n5, n6, exclamation),
    listOf(tilde, n7, n8, n9, at),
    listOf(changeToSymbolsFromNumbers, changeToLastLetters, tinySpace, n0, period, enter, backSpace),
)

// The number pad needs four rows, so landscape uses the same layout.
val longNumbersKeySet: List<List<Key>> = shortNumbersKeySet
