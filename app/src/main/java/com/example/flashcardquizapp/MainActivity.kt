package com.example.flashcardquizapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Flashcard(
    val question: String,
    val answer: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            FlashcardApp()
        }
    }
}

@Composable
fun FlashcardApp() {

    val flashcards = listOf(
        Flashcard("What is the capital of India?", "New Delhi"),
        Flashcard("Who is the Father of Nation?", "Mahatma Gandhi"),
        Flashcard("2 + 2 = ?", "4"),
        Flashcard("National Animal of India?", "Tiger"),
        Flashcard("Largest Planet?", "Jupiter")
    )

    var currentIndex by remember { mutableStateOf(0) }
    var showAnswer by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Flashcard Quiz",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = flashcards[currentIndex].question,
            fontSize = 24.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (showAnswer) {
            Text(
                text = flashcards[currentIndex].answer,
                fontSize = 22.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                showAnswer = !showAnswer
            }
        ) {
            Text("Show Answer")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row {
            Button(
                onClick = {
                    if (currentIndex > 0) {
                        currentIndex--
                        showAnswer = false
                    }
                }
            ) {
                Text("Previous")
            }

            Spacer(modifier = Modifier.width(20.dp))

            Button(
                onClick = {
                    if (currentIndex < flashcards.size - 1) {
                        currentIndex++
                        showAnswer = false
                    }
                }
            ) {
                Text("Next")
            }
        }
    }
}
