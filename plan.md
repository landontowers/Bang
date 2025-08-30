# Bang! Game Development Plan

This document outlines a detailed plan for the development of "Bang!", a Western-themed quick-draw game for Android. The game's core loop, user interface, and potential features are broken down to provide a clear roadmap for implementation in Kotlin.

## 1. Core Gameplay Loop

The game will center on a single, tense dueling round.

*   **Match Start**: The game begins with a visual and audio cue, such as "GET READY!". The screen shows a "shoot" button for each of the two players.
*   **Moderator's Cues**: The NPC moderator will begin a series of verbal cues. The game will start with at least one preliminary phrase, such as "get ready," or "on your mark." Following this, the moderator will either say "Bang!" immediately or use up to six false-start phrases before finally saying "Bang!".
*   **The "False Start" Mechanic**: The moderator's cues will include words that sound similar to "Bang!" (e.g., "BOOM!", "POW!", "SHOT!", "DRAW!"). If a player taps their shoot button during any of these false-start phrases, they instantly lose the round, and the other player is declared the winner.
*   **The "Bang!" Moment**: After a random, unpredictable delay, the moderator will finally say "Bang!".
*   **Winning the Round**: The first player to successfully tap their "shoot" button after the "Bang!" command is declared the winner of the round.
*   **Scoring and Match Victory**: A full match will consist of a series of rounds. The first player to reach a score of 3 wins with a 2-point lead is declared the overall winner. There is no cap on the total number of rounds in a match.

## 2. User Interface (UI) Design

The UI should be simple, clean, and thematic.

*   **Main Screen**: The screen will be split top to bottom. The top portion will be the playing area for Player 1, and the bottom for Player 2. A background image or simple illustration of a saloon or desert setting will reinforce the Western theme.
*   **Player Buttons**: Two large, clearly labeled "shoot" buttons (e.g., with a gun icon). The buttons should have a responsive visual feedback when pressed (e.g., a brief flash or animation).
*   **Moderator Display**: The middle part of the screen will mirror the moderator's phrases and score to both players in a large, easy-to-read font.
*   **Scoreboard**: A simple, persistent scoreboard will show the current round score for each player.
*   **Win/Loss Screens**: After each round, a pop-up screen will announce the winner with a celebratory sound and visual effect (e.g., a "VICTORY!" banner). For the loser, a different sound and message (e.g., "YOU MISSED!") will appear.

## 3. Sound and Visuals

Audio and visual cues are critical for the game's atmosphere and core mechanic.

*   **Sound**:
    *   **Moderator's Voice**: The moderator's phrases will be pre-recorded sound files. They should have a clear, commanding tone.
    *   **SFX**: Gunshot sound for a successful shot, a "clunk" sound for a miss or false start, and a triumphant/losing jingle for end-of-round results.
    *   **Music**: A simple, looping Western-style instrumental track will play in the background.
*   **Visuals**:
    *   **Art Style**: The game will use a pixel art style. This will give it a retro feel and keep the visuals simple and focused.
    *   **Animations**: The game should include subtle animations, such as a camera shake on the gunshot, or a visual representation of a bullet traveling across the screen to the target.

## 4. Next Steps

With these details solidified, we can begin planning the technical implementation. What would you like to do next? We could start by outlining the specific screens (main menu, game screen, etc.) or diving into the core game logic.

## 5. Technical Implementation Plan

This section outlines the technical details for building the "Bang!" game.

### 5.1. Project Structure

*   **`MainActivity.kt`**: The main entry point of the application. It will host the Jetpack Compose UI and manage navigation between different game states (e.g., Main Menu, Game Screen, Score Screen).
*   **`GameViewModel.kt`**: A ViewModel to hold and manage all game-related state (scores, current moderator phrase, game status like "waiting", "active", "round_over"). It will expose this data to the UI using Kotlin Flows or LiveData. It will also handle game logic like processing player inputs and determining round winners.
*   **`SoundManager.kt`**: A singleton or Hilt-injected class responsible for loading and playing all sound effects and music. It will use Android's `MediaPlayer` or `SoundPool` for efficient audio playback.
*   **`Constants.kt`**: A file to store all constant values, such as moderator phrases, sound file names, animation durations, etc.
*   **UI Components (within a `ui` package)**:
    *   **`GameScreen.kt`**: Composable function for the main gameplay screen.
    *   **`PlayerButton.kt`**: A reusable Composable for the "shoot" buttons.
    *   **`ModeratorText.kt`**: Composable to display moderator's cues.
    *   **`Scoreboard.kt`**: Composable for displaying scores.
    *   **`RoundEndDialog.kt`**: Composable for the win/loss pop-up.
*   **Assets and Resources**:
    *   **`res/raw`**: For storing pre-recorded sound files (moderator voice, SFX).
    *   **`res/drawable`**: For storing pixel art images (backgrounds, button icons, etc.).
    *   **`res/layout`**: (Minimal, as we'll primarily use Jetpack Compose) May contain the initial layout for `MainActivity` if needed.

### 5.2. Core Game Logic Implementation (`GameViewModel.kt`)

*   **State Management**:
    *   `gameState`: Enum (e.g., `READY`, `LISTENING`, `BANG_SAID`, `ROUND_OVER`, `GAME_OVER`).
    *   `player1Score`, `player2Score`: Integers.
    *   `currentModeratorPhrase`: String.
    *   `isFalseStartWindowActive`: Boolean (true during preliminary and false-start phrases).
*   **Event Handling**:
    *   `onPlayer1Shoot()`: Function called when Player 1 taps their button.
    *   `onPlayer2Shoot()`: Function called when Player 2 taps their button.
    *   These functions will check `gameState` and `isFalseStartWindowActive` to determine if it's a valid shot, a false start, or too early/late.
*   **Moderator Cue Logic**:
    *   A list of preliminary phrases, false-start phrases, and the "Bang!" phrase.
    *   A coroutine or a handler with delays will be used to iterate through the phrases.
    *   Random selection of false-start phrases and random delay before "Bang!".
    *   Update `currentModeratorPhrase` and `isFalseStartWindowActive` accordingly.
*   **Round Logic**:
    *   `startNewRound()`: Resets relevant states, starts the moderator cue sequence.
    *   `endRound(winner: Player)`: Updates scores, sets `gameState` to `ROUND_OVER`, triggers win/loss display. Checks for overall match victory condition (score of 3 with 2-point lead).
*   **Timer/Delay Mechanism**: Kotlin Coroutines with `delay()` will be used for timing moderator cues and the "Bang!" moment.

### 5.3. UI Implementation (Jetpack Compose)

*   **`GameScreen.kt`**:
    *   Will observe `GameViewModel` state using `collectAsStateWithLifecycle()`.
    *   Arranged with a `Column` or `BoxWithConstraints` to split the screen for two players.
    *   Will display `PlayerButton` for each player, `ModeratorText` in the center, and `Scoreboard`.
*   **`PlayerButton.kt`**:
    *   A `Button` composable with custom styling (pixel art icon, background).
    *   Will invoke `GameViewModel.onPlayer1Shoot()` or `GameViewModel.onPlayer2Shoot()` on click.
    *   Visual feedback on press (e.g., change color, scale).
*   **`ModeratorText.kt`**:
    *   A `Text` composable displaying `GameViewModel.currentModeratorPhrase`.
    *   Large, thematic font.
*   **`Scoreboard.kt`**:
    *   `Row` of `Text` composables displaying `GameViewModel.player1Score` and `GameViewModel.player2Score`.
*   **`RoundEndDialog.kt`**:
    *   A `Dialog` or a conditionally visible Composable that appears when `gameState` is `ROUND_OVER`.
    *   Displays "VICTORY!" or "YOU MISSED!" with appropriate styling and sound.
    *   Button to start the next round or return to the main menu.
*   **Animations**:
    *   Compose Animation APIs (`animate*AsState`, `AnimatedVisibility`, etc.) for button press feedback, screen transitions (if any), and possibly the camera shake effect (e.g., by slightly offsetting the main game view).

### 5.4. Sound Management (`SoundManager.kt`)

*   **Initialization**: Load all sound files into `SoundPool` for low-latency playback of SFX. `MediaPlayer` can be used for background music.
*   **API**:
    *   `playSound(soundId: Int)`: Plays a specific sound effect.
    *   `playModeratorPhrase(phrase: String)`: Maps phrase to a sound file and plays it.
    *   `startMusic()`, `stopMusic()`, `setVolume(level: Float)`.
*   **Integration**: `GameViewModel` will call `SoundManager` methods at appropriate times (e.g., when a moderator cue is given, a shot is fired, a round ends).
*   **Asset Management**: Sound files will be stored in `res/raw`.

### 5.5. Data Persistence

*   **No complex data persistence is required for the core gameplay loop as described.** Scores reset with each new match.
*   **Future Enhancement (Optional)**: If features like high scores or player profiles were added, Android's `SharedPreferences` or a simple Room database could be used. For this initial version, we will focus on the in-match state managed by `GameViewModel`.

### 5.6. Pixel Art and Theming

*   **Drawable Resources**: Pixel art assets (buttons, backgrounds, character sprites if any) will be created and added to `res/drawable`.
*   **Compose Theming**: A custom `MaterialTheme` (or a basic theme) will be defined in `ui/theme/Theme.kt` to set up app-wide colors, typography (pixel art fonts), and shapes that align with the Western pixel art style.

This detailed plan provides a solid foundation for the development process.
