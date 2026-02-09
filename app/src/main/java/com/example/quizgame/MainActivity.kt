package com.example.quizgame

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var questions: List<Question>
    private var currentIndex = 0
    private var score = 0

    private lateinit var tvQuestion: TextView
    private lateinit var tvProgress: TextView
    private lateinit var tvTimer: TextView
    private lateinit var radioGroup: RadioGroup
    private lateinit var options: List<RadioButton>
    private lateinit var btnNext: Button

    private var timer: CountDownTimer? = null
    private val timePerQuestion = 10000L // 10 seconds

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvQuestion = findViewById(R.id.tvQuestion)
        tvProgress = findViewById(R.id.tvProgress)
        tvTimer = findViewById(R.id.tvTimer)
        radioGroup = findViewById(R.id.radioGroup)
        btnNext = findViewById(R.id.btnNext)

        options = listOf(
            findViewById(R.id.option1),
            findViewById(R.id.option2),
            findViewById(R.id.option3),
            findViewById(R.id.option4)
        )

        questions = QuestionRepository.getQuestions()

        showQuestion()

        btnNext.setOnClickListener {
            checkAnswerAndMove()
        }
    }

    private fun showQuestion() {
        resetOptionColors()

        val question = questions[currentIndex]
        tvQuestion.text = question.questionText

        for (i in options.indices) {
            options[i].text = question.options[i]
            options[i].isEnabled = true
        }

        tvProgress.text = "Question ${currentIndex + 1} / ${questions.size}"
        radioGroup.clearCheck()

        startTimer()
    }

    private fun startTimer() {
        timer?.cancel()

        timer = object : CountDownTimer(timePerQuestion, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                tvTimer.text = "Time: ${millisUntilFinished / 1000}"
            }

            override fun onFinish() {
                tvTimer.text = "Time: 0"
                showCorrectAnswer()
                moveNextDelayed()
            }
        }.start()
    }

    private fun checkAnswerAndMove() {
        val selectedId = radioGroup.checkedRadioButtonId

        if (selectedId == -1) {
            Toast.makeText(this, "Select an option", Toast.LENGTH_SHORT).show()
            return
        }

        timer?.cancel()

        val selectedIndex = options.indexOf(findViewById(selectedId))
        val correctIndex = questions[currentIndex].correctAnswerIndex

        if (selectedIndex == correctIndex) {
            score++
            options[selectedIndex].setBackgroundColor(Color.GREEN)
        } else {
            options[selectedIndex].setBackgroundColor(Color.RED)
            options[correctIndex].setBackgroundColor(Color.GREEN)
        }

        disableOptions()
        moveNextDelayed()
    }

    private fun showCorrectAnswer() {
        val correctIndex = questions[currentIndex].correctAnswerIndex
        options[correctIndex].setBackgroundColor(Color.GREEN)
        disableOptions()
    }

    private fun disableOptions() {
        for (option in options) {
            option.isEnabled = false
        }
    }

    private fun moveNextDelayed() {
        btnNext.postDelayed({
            currentIndex++
            if (currentIndex < questions.size) {
                showQuestion()
            } else {
                val intent = Intent(this, ResultActivity::class.java)
                intent.putExtra("SCORE", score)
                intent.putExtra("TOTAL", questions.size)
                startActivity(intent)
                finish()
            }
        }, 1500)
    }

    private fun resetOptionColors() {
        for (option in options) {
            option.setBackgroundColor(Color.TRANSPARENT)
        }
    }
}
