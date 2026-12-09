# ARCHITECTURE

This document outlines the architecture of the application, detailing the major packages, layer responsibilities, and high-level component interactions.

---

## Major Packages and Source Code Components

The application source code is located under `app/src/main/java/comp3350/kaiwe/` and is organized into the following packages:

*   **`presentation/`**
    *   *What it is*: Android Activities, Fragments, and the controllers, adapters and helpers that connect them to the logic layer.
    *   *Sub-packages*: `model/` (activities and fragments), `controller/` (controllers and helpers), `interfaces/` (UI contracts).
    *   *Examples*: `MainActivity`, `LoginController`, `FlashCardAdapter`.
*   **`logic/`**
    *   *What it is*: The core business logic, grouped by feature.
    *   *Sub-packages*: `user/` (accounts and login), `deck/` (decks, flash cards and practice), `pomodoro/` (timer logic), `exceptions/`. `SessionManager` and `StreakTracker` sit at the top level.
    *   *Examples*: `LoginManager`, `DeckWriter`, `PomodoroTimerManager`.
*   **`objects/`**
    *   *What it is*: The domain entities (and their exceptions in `objects/exceptions/`).
    *   *Examples*: `User`, `Deck`, `FlashCard`, `PomodoroTimer`.
*   **`persistence/`**
    *   *What it is*: Data access behind interfaces, with two interchangeable implementations.
    *   *Sub-packages*: `interfaces/`, `sqlite/` (real database), `stubs/` (in-memory), `exceptions/`. `PersistenceFactory` chooses which implementation the app uses.
*   **`utility/`**
    *   *What it is*: Supporting code: the observer interfaces (`observer/`) and wrappers around Android's timer (`androidWrappers/`).
*   **`exceptions/`**
    *   *What it is*: Application-wide exceptions that don't belong to a single layer.
*   **Application Entry Point**
    *   *What it is*: `AppManager.java` initializes the app on startup, creating the persistence and logic-layer objects and handing them to the presentation layer. It contains no logic of its own.
    

## Layer Responsibilities

Responsibilities are divided across a multi-tier architecture to maintain a clear separation of concerns:

| Layer                  | Packages        | Responsibilities                                                                                                                                                                                                  |
|:-----------------------|:----------------|:------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **Presentation Layer** | `presentation/` | Managing user interfaces, handling user touch events and input, rendering activity views, and binding user actions to controllers.                                                                                |
| **Logic Layer**        | `logic/`        | Enforcing business rules, processing user workflows (e.g. login and account management, managing flashcard decks and study sessions, streak tracking, and pomodoro intervals), and handling logic-specific exceptions. |
| **Domain Model Layer** | `objects/`      | Representing core business concepts, data structures, and intrinsic properties (e.g. card prompts and answers, decks, users, timer settings).                                                                     |
| **Persistence Layer**  | `persistence/`  | Abstracting and managing data storage operations through persistence interfaces, with SQLite and in-memory stub implementations selected by `PersistenceFactory`.                                                  |

The `utility/` package (observer interfaces and Android timer wrappers) and the top-level `AppManager` support these layers, and `AppManager` wires them together at startup.

---

## High-Level Component Interaction Flow

Data and control flow through a structured top-down architecture:

```text
 User Action 
  │
  ▼ (Taps button / Starts timer)
 Presentation Layer [Activities / Fragments / Controllers]
  │
  ▼ (Delegates request)
 Logic Layer [Managers / Business Rules]
  ├──>  Domain Model Layer [Entities / Objects]
  │
  ▼ (Queries data through interfaces)
 Persistence Layer [Interfaces -> SQLite / Stub implementations]
  │
  ▼ (Returns data/state)
 Presentation Layer (Refreshes UI)
```

At startup, `AppManager` creates a `PersistenceFactory`, which supplies the persistence implementations to the logic-layer managers. The presentation layer obtains those managers from `AppManager`.

### Architecture Diagram
Architecture Diagram for the **Kà ìwé** app.

![KaIweArchitecture.png](./KaIweArchitecture.png)


## Domain Model

Domain model for the **Kà ìwé** app.

```mermaid
classDiagram

    class User {
        -username: String
        -password: String
        -decks: Set~Deck~
        -lastSelectedDeck: Deck
        -currManageDeckSelected: Deck
        -streak: int
        -lastLogin: String

        + addDeck(Deck d)
        + removeDeck(Deck d)
        + containsDeck(Deck d): boolean
        + incrementStreak(): void
    }
    note for User """
        <li>username != null && username.length > 0</li>
        <li>password != null && password.length > 0</li>
        <li>loop: no null deck in decks</li>
    """
    User "1" --* "*" Deck

    class Deck {
        - id: int
        - name: String
        - cards: List~FlashCard~
        - observers: List~Observer~
        - currCardIndex: int

        + addCard(FlashCard fc): void
        + removeCard(FlashCard fc): void
        + removeCard(int index): void
        + updateCard(int index, FlashCard fc): void
        + getCurrCard(): FlashCard
        + incrementCurrCardIndex(): void
        + decrementCurrCardIndex(): void
        + copy(): Deck
    }
    note for Deck """
        Class Invariants for Deck
        <ul>
            <li> id >= 0 </li>
            <li> name != null && name.Length() > 0 </li>
            <li> cards != null </li>
            <li> loop: no null card in cards </li>
            <li> currCardIndex >= 0 </li>
        </ul>
    """
    Deck "1" --* "*" FlashCard
    Deck ..|> Observable
    
    class FlashCard {
        - id: int
        - prompt: String
        - answer: String
        - isKnown: boolean
    }
    note for FlashCard """
        Class Invariants for FlashCard
        <ul>
            <li> id >= 0 </li>
            <li> prompt != null && prompt.Length() > 0
            <li> answer != null && answer.Length() > 0
        </ul>
    """

    class Observable {
        <<interface>>

        + registerObserver(Observer o): void
        + unregisterObserver(Observer o): void
        + notifyObservers(): void
    }
    
    class PomodoroTimer {
        - breakLengthMinutes: int
        - workLengthMinutes: int
        - currTimer: Timeable
        - sessionsToComplete: int
        - onWorkPeriod: boolean
        - currMinutesLeft: long
        - currSecondsLeft: long

        + beginBreak(Timeable breakTimer): void
        + beginWork(Timeable workTimer): void
        + resetTimer(Timeable freshTimer): void
        + stopTimer(): void
        + resumeTimer(): void
        + completedAllSessions(): boolean
        + updateCurrTimeRemaining(long minutes, long seconds): void
    }
    note for PomodoroTimer """
        Class Invariants for PomodoroTimer
        <ul>
            <li> MIN_PERIOD_MINUTES (2) <= breakLength <= MAX_PERIOD_MINUTES (20)
            <li> MIN_PERIOD_MINUTES (2) <= workLength <= MAX_PERIOD_MINUTES (20)
            <li> currMinutesLeft >= 0
            <li> currSecondsLeft >= 0
            <li> sessionsToComplete >= 0
            <li> sessionsToComplete <= MAX_NUM_SESSIONS (5)
        </ul>
    """

    class AndroidTimer {
        - timer: CountDownTimer
    }
    
    class Timeable {
        <<interface>>
        
        + start(): void
        + cancel(): void
    }
    AndroidTimer ..|> Timeable
    PomodoroTimer --> Timeable
```