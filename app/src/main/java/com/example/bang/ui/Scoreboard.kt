package com.example.bang.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun Scoreboard(player1Score: Int, player2Score: Int, modifier: Modifier = Modifier) {
    Text(text = "Score: P1 - $player1Score | P2 - $player2Score", modifier = modifier)
}