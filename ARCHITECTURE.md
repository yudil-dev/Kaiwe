# ARCHITECTURE.md

This document outlines the architecture of the application, detailing the major packages, layer responsibilities, and high-level component interactions.

---

## Major Packages and Source Code Components

The application source code is located under `app/src/main/java/comp3350/kaiwe/` and is organized into the following packages and key components:

*   **`presentation/`**  
    *   *What it is*: Contains Android Activities, UI controllers, and view-related classes.  
    *   *Key components*: `MainActivity`, `CreateCardActivity`, `FlashCardDisplayActivity`, `PomodoroTimerController`, `PomodoroTimerCreationController`,`PomodoroTimerCreationModel`,`PomodoroTimerModel`,`NavigationBarController`, `FlashCardDisplayActivity`, `FlashCardDisplayController`.
*   **`logic/`**  
    *   *What it is*: Contains the core business logic, managers, and service coordinators  
    *   *Key components*: `FlashCardManager`, `PomodoroTimerManager`, `AccessFlashCards`.
*   **`objects/`**  
    *   *What it is*: Houses the domain entities, data structures, and category classifications.  
    *   *Key components*: `FlashCard`, `Deck`, `PomodoroTimer`, `Timeable`, and category subtypes (`Language`, `Math`, `Science`, `Miscellaneous`).
*   **`persistence/`**  
    *   *What it is*: Handles data access and storage abstraction through interfaces
    *   *Key components*: `IFlashCardPersistence`, `FlashCardPersistenceStub`.
*   **Application Entry Point**  
    *   *What it is*: Manages global application initialization and state. 
    *   *Key component*: `AppManager.java`.

---

## Layer Responsibilities

Responsibilities are divided across a multi-tier architecture to maintain a clear separation of concerns:

| Layer | Packages | Responsibilities |
| :--- | :--- | :--- |
| **Presentation Layer** | `presentation/` | Managing user interfaces, handling user touch events and input, rendering activity views, and binding user actions to controllers. |
| **Logic Layer** | `logic/`, `logic/exceptions/` | Enforcing business rules, processing user workflows (e.g., managing flashcard study sessions and pomodoro intervals), and handling logic-specific exceptions. |
| **Domain Model Layer** | `objects/`, `objects/category/` | Representing core business concepts, data structures, and intrinsic properties (e.g., card prompts and answers, timer settings). |
| **Persistence Layer** | `persistence/` | Abstracting and managing data storage operations through persistence interfaces and supplying the underlying data sources. |

---

## High-Level Component Interaction Flow

Data and control flow through a structured top-down architecture:

```text
 User Action 
  │
  ▼ (Taps button / Starts timer)
 Presentation Layer [Activities / Controllers]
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

![KaIweArchitectureDiagram.jpg](./KaIweArchitectureDiagram.jpg)


## Domain Model

Domain model for the **Kà ìwé** app.

```mermaid
classDiagram
    class Deck {
        - id: number
        - name: String
        - cards: List~Card~

        + addCard(String prompt, String answer): void
        + editCard(Card card, String newPrompt, String newAnswer): void
        + removeCard(Card card): void
    }
    note for Deck """
        Class Invariants for Deck
        <ul>
            <li> name != null && name.Length() > 0 </li>
            <li> cards != null </li>
            <li> loop: no null card in cards </li>
        </ul>
    """
    Deck "1" --* "*" Card
    Deck --o Label
    
    class Label {
        <<Enumeration>>
        SCIENCE
        MATH
        LANGUAGE
        MISC    
    }
    class Card {
        - id: number
        - deckId: number
        - prompt: String
        - answer: String
        
        + equals(card compareTo): boolean
    }
    note for Card """
        Class Invariants for Card
        <ul>
            <li> prompt != null && prompt.Length() > 0
            <li> prompt != null && answer.Length() > 0
        </ul>
    """
    
    class Pomodoro {
        %% Measured in seconds
        - breakLength: int
        - workLength: int
        - currTimer: Timeable
        - sessionsToComplete: int
        - onWorkPeriod: boolean
        - inProgress: boolean
        - isPaused: boolean
        - millisRemainingInSession: long

        + beginBreak(timeable breakTimer): void
        + beginWork(timeable WorkTimer): void
        + resetTimer(timeable freshTimer): void
        + stopTimer(): void
        + resumeTimer(): void
        + completedAllSessions(): Boolean
    }
    note for Pomodoro """
        Class Invariants for Pomodoro
        <ul>
            <li> breakLength > 0
            <li> workLength > 0
            <li> currTimer != null
            <li> sessionsToComplete >= 0
            <li> millisRemainingInSession >= 0
        </ul>
    """

    
    class DecrementingTimer {
        - timer: CountdownTimer
    }
    
    class Timeable {
        <<interface>>
        
        + start(): void
        + cancel(): void
    }
    DecrementingTimer ..|> Timeable
    Pomodoro --> Timeable
```
