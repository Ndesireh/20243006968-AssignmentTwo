# Assignment Two – Whack-a-Mole

An Android reaction game built with Java and XML layouts.

## Run the app

Open the project in Android Studio, sync Gradle, and run the app on an Android device or a Pixel 6 emulator. Use the SDK and Gradle versions configured in the project.

## How to play

1. Select **Play Game**.
2. Tap a mole while it is visible. Each successful tap adds one point.
3. After 30 seconds, enter your name and choose one of the six avatar colours.
4. Submit your score. The leaderboard keeps the five highest scores.

A mole appears at one-second intervals. Tapping an empty hole or tapping the same mole again does not award points. Back cancels a round and returns to the menu. Switching apps pauses the round. Returning resumes the score, mole and remaining time. Saved top scores use local SharedPreferences.

## Structure

- MainActivity: menu and navigation
- GameActivity: nine hole views and game lifecycle
- PlayerActivity: score submission and avatar selection
- LeaderboardActivity: display the top five scores
- Mole: individual hole state
- GameLogic: countdown, random selection and scoring
- Player: name, avatar and score
- Leaderboard: singleton, sorting and local score storage

## Verification

- Run `testDebugUnitTest` for the local model tests.
- Run `connectedDebugAndroidTest` with a connected emulator/device for the navigation and score-display tests.
- Manually verify the 30-second countdown, taps on active and empty holes, input validation, all six colours, saved scores after relaunch and back navigation.
