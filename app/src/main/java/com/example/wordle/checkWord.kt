package com.example.wordle

class CheckWord {
    fun check(word: Array<String>, guessWord: Array<String>): String {
        val outputWord = arrayOfNulls<String>(4)
        for (i in 0..3) {
            if (word[i].equals(guessWord[i], ignoreCase = true)) {
                outputWord[i] = word[i]
            } else {
                outputWord[i] = "X"
            }
        }
        val result = outputWord.joinToString("")
        return result
    }
}