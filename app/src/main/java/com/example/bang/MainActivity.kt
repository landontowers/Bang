package com.example.bang

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.bang.ui.GameScreen // Import GameScreen
import com.example.bang.ui.theme.BangTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BangTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GameScreen() // Call GameScreen
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() { // Renamed preview to avoid conflict if GameScreen has one
    BangTheme {
        GameScreen()
    }
}
