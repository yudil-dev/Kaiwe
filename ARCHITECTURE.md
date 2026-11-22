# ARCHITECTURE.md

This document outlines the architecture of the application, detailing the major packages, layer responsibilities, and high-level component interactions.

---

## Major Packages and Source Code Components

The application source code is located under `app/src/main/java/comp3350/kaiwe/` and is organized into the following packages and key components:

*   **`presentation/`**  
    *   *What it is*: Contains Android Fragments, UI controllers, and view-related classes.  
    *   *Key components*: `MainActivity`, `CreateCardFragment`, `FlashCardDisplayFragment`, `DeckDisplayFragment`, `FlashCardFragment`, `PomodoroTimerCreationFragment`, `PomodoroTimerFragment`, `PomodoroTimerRunningFragment`,
    `PomodoroAlertDisplay`.
*   **`logic/`**  
    *   *What it is*: Contains the core business logic, managers, and service coordinators  
    *   *Key components*: `DeckReader`, `DeckWriter`, `PomodoroTimerManager`, `UserManager`.
*   **`objects/`**  
    *   *What it is*: Houses the domain entities.  
    *   *Key components*: `FlashCard`, `Deck`, `PomodoroTimer`, `User`.
*   **`persistence/`**  
    *   *What it is*: Handles data access and storage abstraction through interfaces
    *   *Key components*: `DeckPersistenceStub`.
*   **`utility/`**  
    *   *What it is*: Contains supporting files for program functionality
    *   *Key components*: `Observable`, `Observer`, `AndroidTimer`, `AndroidTimerBuilder`.
*   **Application Entry Point**  
    *   *What it is*: Manages global application initialization and state. 
    *   *Key component*: `AppManager.java`.

---

## Layer Responsibilities

Responsibilities are divided across a multi-tier architecture to maintain a clear separation of concerns:

| Layer                  | Packages        | Responsibilities                                                                                                                                              |
|:-----------------------|:----------------|:--------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **Presentation Layer** | `presentation/` | Managing user interfaces, handling user touch events and input, rendering activity views, and binding user actions to controllers.                            |
| **Logic Layer**        | `logic/`        | Enforcing business rules, processing user workflows (e.g., managing flashcard study sessions and pomodoro intervals), and handling logic-specific exceptions. |
| **Domain Model Layer** | `objects/`      | Representing core business concepts, data structures, and intrinsic properties (e.g., card prompts and answers, timer settings).                              |
| **Persistence Layer**  | `persistence/`  | Abstracting and managing data storage operations through persistence interfaces and supplying the underlying data sources.                                    |

---

## High-Level Component Interaction Flow

Data and control flow through a structured top-down architecture:

```text
 User Action 
  │
  ▼ (Taps button / Starts timer)
 Presentation Layer [Fragments / Controllers]
  │
  ▼ (Delegates request)
 Logic Layer [Managers / Business Rules]
  ├──>  Domain Model Layer [Entities / Objects]
  │
  ▼ (Queries data)
 Persistence Layer [Interfaces & Stubs]
  │
  ▼ (Returns data/state)
 Presentation Layer (Refreshes UI)
```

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

        + addDeck(Deck d)
        + removeDeck(Deck d)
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
        - cards: List~Card~
        - currCardIndex: int

        + addCard(FlashCard fc): void
        + removeCard(FlashCard fc): void
        + getCurrFlashCard(): FlashCard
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
    
    class FlashCard {
        - id: int
        - prompt: String
        - answer: String
    }
    note for FlashCard """
        Class Invariants for FlashCard
        <ul>
            <li> id >= 0 <li>
            <li> prompt != null && prompt.Length() > 0
            <li> answer != null && answer.Length() > 0
        </ul>
    """
    
    class Pomodoro {
        - breakLengthMinutes: int
        - workLengthMinutes: int
        - currTimer: Timeable
        - sessionsToComplete: int
        - onWorkPeriod: boolean
        - currMinutesLeft: long
        - currSecondsLeft: long

        + beginBreak(timeable breakTimer): void
        + beginWork(timeable workTimer): void
        + resetTimer(timeable freshTimer): void
        + stopTimer(): void
        + resumeTimer(): void
        + updateCurrTimeRemaining(long minutes, long seconds): void
    }
    note for Pomodoro """
        Class Invariants for Pomodoro
        <ul>
            <li> breakLength > 0
            <li> workLength > 0
            <li> currMinutesLeft > 0
            <li> currSecondsLeft > 0
            <li> currTimer != null
            <li> sessionsToComplete >= 0
        </ul>
    """

    
    class AndroidTimer {
        - timer: CountdownTimer
    }
    
    class Timeable {
        <<interface>>
        
        + start(): void
        + cancel(): void
    }
    AndroidTimer ..|> Timeable
    Pomodoro --> Timeable
```
