# Kà ìwé

## Overview
A flashcard-based study app that creates and supports healthy study habits for students. Users create an account, organize their material into decks of flashcards, and practice each deck in the Practice tab. A daily study streak keeps them coming back, and a built-in Pomodoro timer encourages focused sessions with regular breaks.

### Website - [https://kaiwe.dextersig.ca](https://kaiwe.dextersig.ca)
The project website, including its source code and associated assets, is stored inside the `website` folder of the root project.

## Android Studio + SDK requirements
1. Android Studio Version: Quail 4 (2026.1.4)
2. Compile SDK: Android API 37
3. Target SDK: Android API 37
4. Minimum SDK: Android API 26

# Instructions
*Instructions are specific to Android Studio IDE.*

Clone the repository to your local device. Ensure the `main` branch is selected.

## Build + Run
1. Import the project into Android Studio.
2. Ensure the `app` configuration is selected.
3. Press the green play button in the top navigation bar.

### Default Account Information
Both the stub and SQLite implementations of the persistence layer include a default account that includes an initial deck and some flash cards.

* **Username:** admin
* **Password:** admin

## Tests

### Unit Tests
1. Right-click on the `comp3350.kaiwe (test)` package.
2. Select "Run 'Tests in 'comp3350.k...' with Coverage".

### UI + Integration Tests 
1. Right-click on the `comp3350.kaiwe (androidTest)` package.
2. Select "Run 'Tests in comp3350.k...' ".

### Vision - [VISION.md](./VISION.md)
### Architecture - [ARCHITECTURE.md](./ARCHITECTURE.md)
### Retrospective - [RETROSPECTIVE.md](./RETROSPECTIVE.md)
