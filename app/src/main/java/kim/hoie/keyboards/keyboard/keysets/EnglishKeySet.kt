package kim.hoie.keyboards.keyboard.keysets

import kim.hoie.keyboards.keyboard.keys.EnglishKey
import kim.hoie.keyboards.keyboard.keys.Key
import kim.hoie.keyboards.keyboard.keys.OnTapUtilKey
import kim.hoie.keyboards.keyboard.keys.UtilKey
import kim.hoie.keyboards.keyboard.utils.CUSTOM_GRAY_4
import kim.hoie.keyboards.keyboard.utils.characterCount

private val KQ = EnglishKey(first = "K", second = "Q")
private val BV = EnglishKey(first = "B", second = "V")
private val ZX = EnglishKey(first = "Z", second = "X")
private val D = EnglishKey(first = "D")
private val T = EnglishKey(first = "T")
private val G = EnglishKey(first = "G")
private val J = EnglishKey(first = "J")
private val H = EnglishKey(first = "H")
private val S = EnglishKey(first = "S")
private val R = EnglishKey(first = "R")
private val C = EnglishKey(first = "C")
private val P = EnglishKey(first = "P")
private val F = EnglishKey(first = "F")
private val N = EnglishKey(first = "N")
private val M = EnglishKey(first = "M")
private val L = EnglishKey(first = "L")
private val WWH = EnglishKey(first = "W", second = "WH", backgroundColor = CUSTOM_GRAY_4)
private val O = EnglishKey(first = "O", backgroundColor = CUSTOM_GRAY_4)
private val A = EnglishKey(first = "A", backgroundColor = CUSTOM_GRAY_4)
private val Y = EnglishKey(first = "Y", backgroundColor = CUSTOM_GRAY_4)
private val I = EnglishKey(first = "I", backgroundColor = CUSTOM_GRAY_4)
private val E = EnglishKey(first = "E", backgroundColor = CUSTOM_GRAY_4)
private val U = EnglishKey(first = "U", backgroundColor = CUSTOM_GRAY_4)

/** Words typed without an apostrophe and what they are replaced with. */
private val contractions = mapOf(
    "Dont" to "Don't",
    "dont" to "don't",
    "Doesnt" to "Doesn't",
    "doesnt" to "doesn't",
    "Didnt" to "Didn't",
    "didnt" to "didn't",
    "Cant" to "Can't",
    "cant" to "can't",
    "Couldnt" to "Couldn't",
    "couldnt" to "couldn't",
    "Couldve" to "Could've",
    "couldve" to "could've",
    "Shouldnt" to "Shouldn't",
    "shouldnt" to "shouldn't",
    "Shouldve" to "Should've",
    "shouldve" to "should've",
    "Wont" to "Won't",
    "wont" to "won't",
    "Wouldnt" to "Wouldn't",
    "wouldnt" to "wouldn't",
    "Wouldve" to "Would've",
    "wouldve" to "would've",
    "Mustnt" to "Mustn't",
    "mustnt" to "mustn't",
    "Mustve" to "Must've",
    "mustve" to "must've",
    "Havent" to "Haven't",
    "havent" to "haven't",
    "Hasnt" to "Hasn't",
    "hasnt" to "hasn't",
    "Hadnt" to "Hadn't",
    "hadnt" to "hadn't",
    "Isnt" to "Isn't",
    "isnt" to "isn't",
    "Wasnt" to "Wasn't",
    "wasnt" to "wasn't",
    "Arent" to "Aren't",
    "arent" to "aren't",
    "Werent" to "Weren't",
    "werent" to "weren't",
    "Aint" to "Ain't",
    "aint" to "ain't",
    "Im" to "I'm",
    "Ive" to "I've",
    "Ill" to "I'll",
    "Id" to "I'd",
    "Youre" to "You're",
    "youre" to "you're",
    "Youve" to "You've",
    "youve" to "you've",
    "Youll" to "You'll",
    "youll" to "you'll",
    "Youd" to "You'd",
    "youd" to "you'd",
    "Theyre" to "They're",
    "theyre" to "they're",
    "Theyve" to "They've",
    "theyve" to "they've",
    "Theyll" to "They'll",
    "theyll" to "they'll",
    "Shes" to "She's",
    "shes" to "she's",
    "Hes" to "He's",
    "hes" to "he's",
    "Itll" to "It'll",
    "itll" to "it'll",
    "Itd" to "It'd",
    "itd" to "it'd",
    "Thats" to "That's",
    "thats" to "that's",
    "Thatll" to "That'll",
    "thatll" to "that'll",
    "Thatd" to "That'd",
    "thatd" to "that'd",
    "Theres" to "There's",
    "theres" to "there's",
    "Heres" to "Here's",
    "heres" to "here's",
    "Lets" to "Let's",
    "Whats" to "What's",
    "Whos" to "Who's",
    "Wheres" to "Where's",
    "Whens" to "When's",
    "Hows" to "How's",
)

val onTapEnglishSpace: OnTapUtilKey = { document, context ->
    if (context.isDoubleTapped()) {
        document.deleteBackward()
        document.insertText(". ")
    } else {
        val beforeText = document.documentContextBeforeInput
        val lastWord = beforeText?.split(" ")?.lastOrNull { it.isNotEmpty() }
        val replacement = lastWord?.let { contractions[it] }
        if (lastWord != null && replacement != null) {
            repeat(characterCount(lastWord)) { document.deleteBackward() }
            document.insertText(replacement)
        }
        document.insertText(" ")
    }
}

val longEnglishSpace = UtilKey(id = "englishSpace", span = 4, onTap = onTapEnglishSpace)

val shortEnglishSpace = UtilKey(id = "englishSpace", span = 2, onTap = onTapEnglishSpace)

val shortEnglishKeySet: List<List<Key>> = listOf(
    listOf(KQ, D, T, R, L, U, I, O),
    listOf(F, P, H, S, G, J, A, E),
    listOf(shift, ZX, C, BV, N, M, WWH, Y),
    listOf(changeToSymbols, changeToKorean, longEnglishSpace, enter, backSpace),
)

val longEnglishKeySet: List<List<Key>> = listOf(
    listOf(KQ, D, T, R, L, U, I, O, changeToSymbols, changeToKorean),
    listOf(F, P, H, S, G, J, A, E, enter, backSpace),
    listOf(shift, ZX, C, BV, N, M, WWH, Y, shortEnglishSpace),
)
