package com.example.myfirstapp // <-- CHANGE THIS to match your actual package name

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GuessingGame()
                }
            }
        }
    }
}

@Composable
fun GuessingGame() {
    var secretNumber by remember { mutableIntStateOf(Random.nextInt(1, 101)) }
    var userGuess by remember { mutableStateOf("") }
    var feedback by remember { mutableStateOf("Enter a number (1-100)") }
    var attempts by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Number Guessing Game", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = feedback)
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = userGuess,
            onValueChange = { if (it.all { char -> char.isDigit() }) userGuess = it },
            label = { Text("Your Guess") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            val guess = userGuess.toIntOrNull()
            if (guess != null) {
                attempts++
                feedback = when {
                    guess < secretNumber -> "Too Low!"
                    guess > secretNumber -> "Too High!"
                    else -> "Correct! Tries: $attempts"
                }
            }
            userGuess = ""
        }) {
            Text("Guess")
        }
    }
}