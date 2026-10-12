# Pomodoro Feature Test Cases

### Timer

- Start timer method causes timer to count down
- Pause timer method causes timer to cease incrementing
  - Timer remains at previous value
- Stop timer method causes timer to cease incrementing, and resets timer properties
- Timer amount switches to break value after work timer has finished
- Timer amount switches to work value after break timer has finished
- Timer stops after total specified iterations have completed
- Tracked iteration amount increments after work/break cycle completes