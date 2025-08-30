package com.example.bang.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun GameScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceAround
    ) {
        PlayerButton(playerLabel = "Player 1", onClick = { /* TODO */ })
        Spacer(modifier = Modifier.height(16.dp))
        ModeratorText(text = "Moderator's Cue Will Appear Here")
        Spacer(modifier = Modifier.height(16.dp))
        Scoreboard(player1Score = 0, player2Score = 0)
        Spacer(modifier = Modifier.height(16.dp))
        PlayerButton(playerLabel = "Player 2", onClick = { /* TODO */ })
    }
}