# Pomodoro Timer

## Project Context

Pomodoro Timer is a productivity application designed to help users manage
their time. This is based on the Pomodoro technique, which alternates between
focused work sessions—typically for 25 minutes—and breaks, usually 5 minutes.
The application allows users to control their timer, select session types,
and receive completion notifications.

## Architecture

Monolithic application implemented in Java, running as a single deployable
system with a console-based user interface.

## Functional Requirements

- Allow the user to select a session type.
- Allow the user to start, pause, resume, and reset the timer.
- Run the countdown independently of user input.
- Notify the user when a session is complete.
- Handle invalid session selections and timer actions.

## Use Cases

| ID | Use Case | Primary Actor | Supporting Actor |
|---|---|---|---|
| UC-1 | Select Session | User | None |
| UC-2 | Control Timer | User | None |
| UC-3 | Run Countdown | System (included by UC-2) | None |
| UC-4 | Notify Session Completion | System (extends UC-3) | None |

### UML Use Case Diagram

![Use Case Diagram](diagrams/use-case.png)

### UC-1: Select Session

**Actor:** User.

**Precondition:** The timer is idle, and the three session types
(Focus, Short Break, and Long Break) are predefined.

**Main Flow:**

1. User requests to select a session type.
2. System displays the available session types.
3. User selects a session type.
4. System creates the selected session.
5. System sets the timer to the specific time duration.

**Alternate Flows:**

- 3a. User picks an invalid session type: reject with
  `SESSION_NOT_FOUND` and display an error.

**Postcondition:** The selected session and its duration are set,
and the timer is ready to start.

#### Predefined Session Types

| Session Type | Duration |
|---|---|
| Focus | 25 minutes |
| Short Break | 5 minutes |
| Long Break | 15 minutes |

### UC-2: Control Timer

**Actor:** User.

**Precondition:** A valid session has been selected.

**Main Flow:**

1. User requests to start the timer.
2. System changes the timer state to running.
3. System begins the countdown (UC-3).
4. User can pause, resume, or reset the timer.

**Alternate Flows:**

- 4a. User pauses the timer: the countdown temporarily stops.
- 4b. User resumes the timer: the countdown continues from
  the remaining time.
- 4c. User resets the timer: the countdown stops and the
  original session duration is restored.
- 4d. User requests an invalid action for the current timer
  state: reject with `INVALID_ACTION`.

**Postcondition:** The timer's state and remaining time reflect
the user's requested action.

### UC-3: Run Countdown

**Actor:** System (included by UC-2 during start or resume).

**Precondition:** The timer is in the running state.

**Main Flow:**

1. System decreases the remaining time every second.
2. System checks whether the remaining time has reached zero.
3. If the timer reaches zero, the system stops the countdown
   and triggers UC-4.

**Postcondition:** The remaining time is updated.

### UC-4: Notify Session Completion

**Actor:** System (extends UC-3).

**Precondition:** The countdown has reached zero.

**Main Flow:**

1. System notifies its registered observers.
2. System displays a session completion message.
3. System returns the timer to the idle state.

**Postcondition:** The user has been notified that the session
is complete.

## Acceptance Criteria

| ID | Given | When | Then |
|---|---|---|---|
| AC-1 | Timer is idle | User selects Focus | Time set to 25 minutes |
| AC-2 | Timer is idle | User selects an invalid session | Error `SESSION_NOT_FOUND`, session unchanged |
| AC-3 | A session is selected and ready | User starts the timer | Running state, countdown begins |
| AC-4 | Timer is running | User pauses the timer | Paused state, remaining time unchanged |
| AC-5 | Timer is paused | User resumes the timer | Running state, countdown continues |
| AC-6 | Timer has elapsed time | User resets the timer | Idle state, original duration restored |
| AC-7 | Timer is running | Countdown reaches zero | Completion notification, idle state |
| AC-8 | Timer is in any state | User requests an invalid action | Error `INVALID_ACTION`, timer unchanged |

## Design Patterns

| Pattern | Where it appears | Design reason |
|---|---|---|
| State | `TimerState` and its three implementations | Separates behavior for idle, running, and paused states. |
| Strategy | `SessionStrategy` and its three implementations | A new session type can be added without changing the timer logic. |
| Factory | `SessionFactory` | Creates session types in one place. |
| Command | `TimerCommand` and its four implementations | Encapsulates timer operations as individual commands. |
| Singleton | `TimerManager` | Ensures only one timer manager instance exists. |
| Observer | `TimerObserver` and `NotificationObserver` | Session completion notifications are separated from countdown logic. |
| Facade | `PomodoroFacade` | Provides a simple interface for timer operations. |

## UML Class Diagram

![Class Diagram](diagrams/class-diagram.png)

## Packaging Information

All components are contained within a single Java application.

```text
src/main/java/com/example/pomodoro/

presentation/
    Driver

application/
    PomodoroFacade
    TimerCommand
    StartCommand
    PauseCommand
    ResumeCommand
    ResetCommand

domain/
    TimerManager
    TimerState
    IdleState
    RunningState
    PausedState
    SessionStrategy
    FocusSession
    ShortBreakSession
    LongBreakSession
    SessionFactory
    TimerObserver

infrastructure/
    NotificationObserver
```

## UML Sequence Diagram

![Sequence Diagram](diagrams/sequence-diagram.png)

## Refactoring

The initial AI-generated code was refactored according to Clean Code.

| Before | After | Benefit |
|---|---|---|
| Long main() method | Extracted smaller methods | Readability |
| Ambiguous variable names | Added more descriptive names | Clarity |
| Magic numbers | Named constants | Makes time conversions easier to understand and maintain. |
| Duplicate reset logic | Shared resetToIdle() method | Future changes only need to be made in one location |
| Repeated invalid-action methods | Default interface methods | Simplified state implementation |
| Driver directly accessed TimerManager | Access through PomodoroFacade | Hides internal timer operations |
| Inconsistent formatting | Consistent braces, spacing, and indentation |  Makes the code easier to read, navigate, and review. |