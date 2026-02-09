package com.example.quizgame

object QuestionRepository {

    fun getQuestions(): List<Question> {
        return listOf(

            Question(
                questionText = "What is the capital of India?",
                options = listOf("Mumbai", "Delhi", "Chennai", "Kolkata"),
                correctAnswerIndex = 1
            ),

            Question(
                questionText = "Which language is used for Android development?",
                options = listOf("Swift", "Kotlin", "Python", "C#"),
                correctAnswerIndex = 1
            ),

            Question(
                questionText = "2 + 2 = ?",
                options = listOf("3", "4", "5", "6"),
                correctAnswerIndex = 1
            ),

            Question(
                questionText = "Which company develops Android?",
                options = listOf("Apple", "Microsoft", "Google", "Amazon"),
                correctAnswerIndex = 2
            )

        )
    }
}
