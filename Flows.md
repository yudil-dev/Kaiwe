# Flows of Interaction
Basic flows of interaction for the minimum viable product(MVP) of the study app **Kà ìwé**.

## Overall Flow
```mermaid

```

### Pomodoro Timer
```mermaid
flowchart LR

%% ----------------------------------
%%  POMODORO FLOW
%% ----------------------------------
    subgraph Pomodoro Flow
        pomoPage[[Pomodoro Page]]

        %% EDIT TIMERS
        pomoPage -- Enter Pomodoro timer --> updatePomoTimer{Update Pomodoro Timer}
        pomoPage -- Enter Short Break timer --> updateSBTimer{Update Short Break Timer}
        pomoPage -- Enter Long Break timer --> updateLBTimer{Update Long Break Timer}

        updatePomoTimer -. Shows Updated Pomodoro Timer .-> timeSet
        updateSBTimer -. Shows Updated Short Break Timer .-> timeSet
        updateLBTimer -. Shows Updated Long Break Timer .-> timeSet
        
        timeSet[[Time Set Successfully]]
        
        %% USE TIMERS
        pomoPage -- Start Pomodoro Timer --> processTime{Process Timer}
        pomoPage -- Start Short Break Timer --> processTime
        pomoPage -- Start Long Break Timer --> processTime
        
        processTime -. Show Current Timer .-> isTimerFinished{Is Timer Finished?}
        isTimerFinished -. No .-> processTime
        isTimerFinished -. Yes .-> timerFinished[[Timer Finished]]

    end
```

### Flash Cards
```mermaid
flowchart LR

%% ----------------------------------
%%  FLASH CARD USE
%% ----------------------------------
    subgraph Flash Card
        flashCard[[Front of Flash Card]]

        %% SHOW ANSWER
        flashCard -- User Selects Show answer --> showAnswer{Show Answer}
        showAnswer -- User selects ✓ or x --> updateScore{Update Score}
        updateScore -. Goes to next card .-> nextCard[[Go to next card]]
        
    end
```


### Flash Card Management
```mermaid
flowchart LR

%% ----------------------------------
%%  FLASH CARD MANAGEMENT
%% ----------------------------------
    subgraph Flash Card Management
        flashCardManagement[[Flash Card Management Home]]

        %% MANAGE FLASH CARDS
        flashCardManagement -- User Selects Add a Flash Card --> addCard[Add Flash Card]
        flashCardManagement -- User Selects Edit a Flash Card --> editCard[Edit Flash Card]
        flashCardManagement -- User Selects Remove a Flash Card --> removeCard[Remove Flash Card]
        
        %% USER COMPLETES MANAGEMENT
        addCard -. "Card Added. Return to Flash Card Management Home" .-> flashCardManagement
        editCard -. "Card Edited successfully. Return to Flash Card Management Home" .-> flashCardManagement
        removeCard -. "Card Deleted. Return to Flash Card Management Home" .-> flashCardManagement
        
        %% USER CANCELS
        addCard -. "User selects cancel. Return to Flash Card Management Home" .-> flashCardManagement
        editCard -. "User selects cancel. Return to Flash Card Management Home" .-> flashCardManagement
        removeCard -. "User selects cancel. Return to Flash Card Management Home" .-> flashCardManagement
        
        flashCardManagement -- User selects Exit Flash Card Management --> exitManagement[[Exit to Flash Card Deck]]
    end

%% ----------------------------------
%%  FLASH CARD ADD
%% ----------------------------------
    subgraph Add Flash Card
        addHome[[Add Flash Card Screen]] 
        addHome -- "User Enters term/question and answer" --> addTerm{Add term}
        addTerm -. Either field is empty .-> addHome
        addTerm -. "Term/question and answer added" .-> addSuccess[[Flash Card Added]]
        
        %% USER CANCELS
        addHome -- User Selects Cancel --> cancelAdd[[User Cancels]]
    end



%% ----------------------------------
%%  FLASH CARD EDIT
%% ----------------------------------
    subgraph Edit Flash Card
        editHome[[Edit Flash Card Screen]]
        editHome -- "User Enters updated term/question and answer" --> editTerm{Update term}
        editTerm -. Either field is empty .-> editHome
        editTerm -. "Term/question and answer updated" .-> editSuccess[[Flash Card Updated]]

        %% USER CANCELS
        editHome -- User Selects Cancel --> cancelEdit[[User Cancels]]
    end
    
%% ----------------------------------
%%  FLASH CARD DELETE
%% ----------------------------------
    subgraph Delete Flash Card
        deleteHome[[Delete Flash Card Screen]]
        deleteHome -- "User Selects Flash Card to delete" --> deleteCard{Delete Card}
        deleteCard -. "Flash Card deleted" .-> deleteSuccess[[Flash Card Deleted]]

        %% USER CANCELS
        deleteHome -- User Selects Cancel --> cancelDelete[[User Cancels]]
    end
    
```

### Decks
```mermaid
flowchart LR

%% ----------------------------------
%%  DECKS
%% ----------------------------------
    subgraph Decks
        deckHome[[Deck View]]

        %% SHOW ANSWER
        deckHome -- User Selects Start --> useFlashCards[Go Through Deck of Cards]
        useFlashCards -. Next Card .-> useFlashCards
        useFlashCards -. Display Score .-> deckDone[[Deck complete]]
    end
```
