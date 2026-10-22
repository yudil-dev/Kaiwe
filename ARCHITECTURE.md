# ARCHITECTURE.md

This document outlines the architecture of the application, detailing the major packages, layer responsibilities, and high-level component interactions.

---

## 1. Major Packages and Source Code Components

The application source code is located under `app/src/main/java/comp3350/kaiwe/` and is organized into the following packages and key components:

*   **`presentation/` & `ui/`**  
    *   *What it is*: Contains Android Activities, UI controllers, and view-related classes.  
    *   *Key components*: `MainActivity`, `CreateCardActivity`, `FlashCardDisplayActivity`, `PomodoroTimerController`, `PomodoroTimerCreationController`,`PomodoroTimerCreationModel`,`PomodoroTimerModel`,`NavigationBarController`, `FlashCardDisplayActivity`, `FlashCardDisplayController`.
*   **`logic/`**  
    *   *What it is*: Contains the core business logic, managers, and service coordinators  
    *   *Key components*: `FlashCardManager`, `PomodoroTimerManager`, `AccessFlashCards`.
*   **`model/` & `objects/`**  
    *   *What it is*: Houses the domain entities, data structures, and category classifications.  
    *   *Key components*: `FlashCard`, `Deck`, `PomodoroTimer`, `Timeable`, and category subtypes (`Language`, `Math`, `Science`, `Miscellaneous`).
*   **`persistence/`**  
    *   *What it is*: Handles data access and storage abstraction through interfaces
    *   *Key components*: `IFlashCardPersistence`, `FlashCardPersistenceStub`.
*   **Application Entry Point**  
    *   *What it is*: Manages global application initialization and state. 
    *   *Key component*: `AppManager.java`.

---

## 2. Layer Responsibilities

Responsibilities are divided across a multi-tier architecture to maintain a clear separation of concerns:

| Layer | Packages | Responsibilities |
| :--- | :--- | :--- |
| **Presentation Layer** | `presentation/`, `ui/` | Managing user interfaces, handling user touch events and input, rendering activity views, and binding user actions to controllers. |
| **Logic Layer** | `logic/`, `logic/exceptions/` | Enforcing business rules, processing user workflows (e.g., managing flashcard study sessions and pomodoro intervals), and handling logic-specific exceptions. |
| **Domain Model Layer** | `model/`, `objects/`, `objects/category/` | Representing core business concepts, data structures, and intrinsic properties (e.g., card prompts and answers, timer settings). |
| **Persistence Layer** | `persistence/` | Abstracting and managing data storage operations through persistence interfaces and supplying the underlying data sources. |

---

# 🔄 3. High-Level Component Interaction Flow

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