package com.example.wordle

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import android.widget.TextView
import android.widget.Button
import android.view.View
import com.google.android.material.textfield.TextInputEditText

import kotlin.text.equals


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var randomWord = FourLetterWordList.getRandomFourLetterWord()
        var randomWordArray = randomWord.map(Char::toString).toTypedArray()

        var userInput = findViewById<TextInputEditText>(R.id.inputEditText)
        var submitButton = findViewById<Button>(R.id.submitButton)
        var newGameButton = findViewById<Button>(R.id.newGame)

        var titleOneA = findViewById<TextView>(R.id.textView1)
        var titleOneB = findViewById<TextView>(R.id.textView2)
        var titleTwoA = findViewById<TextView>(R.id.textView3)
        var titleTwoB = findViewById<TextView>(R.id.textView4)
        var titleThreeA = findViewById<TextView>(R.id.textView5)
        var titleThreeB = findViewById<TextView>(R.id.textView6)


        var inputOneA = findViewById<TextView>(R.id.textView7)
        var checkOneB = findViewById<TextView>(R.id.textView8)
        var inputTwoA = findViewById<TextView>(R.id.textView9)
        var checkTwoB = findViewById<TextView>(R.id.textView10)
        var inputThreeA = findViewById<TextView>(R.id.textView11)
        var checkThreeB = findViewById<TextView>(R.id.textView12)

        var alertText = findViewById<TextView>(R.id.alertText)

        var clickCounter = 0

        submitButton.setOnClickListener {
            val userGuess: String = userInput.text.toString()
            val userGuessArr: Array<String> = userGuess.map { it.toString() }.toTypedArray()
            val checkFunc = CheckWord()

            if (userGuess.length == 4 && userGuess.all { it.isLetter() }) {
                alertText.visibility = View.INVISIBLE
                if (clickCounter == 0) {
                    titleOneA.visibility = View.VISIBLE
                    inputOneA.text = userGuess
                    inputOneA.visibility = View.VISIBLE
                    val checkVal = checkFunc.check(randomWordArray, userGuessArr)
                    titleOneB.visibility = View.VISIBLE
                    checkOneB.text = checkVal
                    checkOneB.visibility = View.VISIBLE
                }
                if (clickCounter == 1) {
                    titleTwoA.visibility = View.VISIBLE
                    inputTwoA.text = userGuess
                    inputTwoA.visibility = View.VISIBLE
                    val checkVal = checkFunc.check(randomWordArray, userGuessArr)
                    titleTwoB.visibility = View.VISIBLE
                    checkTwoB.text = checkVal
                    checkTwoB.visibility = View.VISIBLE
                }
                if (clickCounter == 2) {
                    titleThreeA.visibility = View.VISIBLE
                    inputThreeA.text = userGuess
                    inputThreeA.visibility = View.VISIBLE
                    val checkVal = checkFunc.check(randomWordArray, userGuessArr)
                    titleThreeB.visibility = View.VISIBLE
                    checkThreeB.text = checkVal
                    checkThreeB.visibility = View.VISIBLE
                    clickCounter = 0
                    alertText.visibility = View.VISIBLE
                    alertText.text = randomWord
                    submitButton.visibility = View.INVISIBLE
                    newGameButton.visibility = View.VISIBLE
                }

                clickCounter++
            } else {
                alertText.text = "enter a 4 letter word"
                alertText.visibility = View.VISIBLE
            }

            val checkVal = checkFunc.check(randomWordArray, userGuessArr)
            if (checkVal.equals(userGuess, ignoreCase = true)) {
                clickCounter = 0
                alertText.visibility = View.VISIBLE
                alertText.text = randomWord
                newGameButton.visibility = View.VISIBLE
                submitButton.visibility = View.INVISIBLE
            }

        }

        newGameButton.setOnClickListener {
            clickCounter = 0
            newGameButton.visibility = View.INVISIBLE
            submitButton.visibility = View.VISIBLE
            randomWord = FourLetterWordList.getRandomFourLetterWord()
            randomWordArray = randomWord.map(Char::toString).toTypedArray()
            titleOneA.visibility = View.INVISIBLE
            inputOneA.visibility = View.INVISIBLE
            titleOneB.visibility = View.INVISIBLE
            checkOneB.visibility = View.INVISIBLE

            titleTwoA.visibility = View.INVISIBLE
            inputTwoA.visibility = View.INVISIBLE
            titleTwoB.visibility = View.INVISIBLE
            checkTwoB.visibility = View.INVISIBLE

            titleThreeA.visibility = View.INVISIBLE
            inputThreeA.visibility = View.INVISIBLE
            titleThreeB.visibility = View.INVISIBLE
            checkThreeB.visibility = View.INVISIBLE

            alertText.visibility = View.INVISIBLE
            alertText.text = randomWord
        }

    }
}
