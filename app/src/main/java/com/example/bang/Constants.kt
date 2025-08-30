package com.example.bang

object Constants {

    // Moderator Phrases
    val PRELIMINARY_PHRASES = listOf(
        "GET READY!",
        "ON YOUR MARK!"
    )

    val FALSE_START_PHRASES = listOf(
        "BOOM!",
        "POW!",
        "SHOT!",
        "DRAW!"
        // Add more if desired, as plan mentions "up to six"
    )

    const val BANG_PHRASE = "BANG!"

    // Sound File Names (Placeholders - replace with actual file names without extensions)
    object Sounds {
        const val MODERATOR_GET_READY = "get_ready"
        const val MODERATOR_ON_YOUR_MARK = "on_your_mark"
        const val MODERATOR_BOOM = "boom"
        const val MODERATOR_POW = "pow"
        const val MODERATOR_SHOT = "shot"
        const val MODERATOR_DRAW = "draw"
        const val MODERATOR_BANG = "bang"

        const val SFX_GUNSHOT = "gunshot"
        const val SFX_FALSE_START = "false_start_clunk" // "clunk" sound for false start
        const val SFX_ROUND_WIN = "round_win_jingle"
        const val SFX_ROUND_LOSE = "round_lose_jingle" // "YOU MISSED!" sound
        const val MUSIC_BACKGROUND = "western_background_music"
    }

    // Durations (in milliseconds)
    object Durations {
        const val DEFAULT_ANIMATION_DURATION = 300L
        const val MODERATOR_CUE_MIN_DELAY = 1000L // Min delay between moderator cues
        const val MODERATOR_CUE_MAX_DELAY = 3000L // Max delay between moderator cues
        const val BANG_MIN_DELAY = 1500L          // Min delay after last preliminary/false start before "Bang!"
        const val BANG_MAX_DELAY = 4000L          // Max delay after last preliminary/false start before "Bang!"
    }

    // Scoring
    const val SCORE_TO_WIN_MATCH = 3
    const val MIN_LEAD_TO_WIN_MATCH = 2

    // UI related (can add more as needed)
    const val PLAYER_1_NAME = "Player 1"
    const val PLAYER_2_NAME = "Player 2"
}
