# Software Design Patterns – Project README
Course: CSE336s — Software Design Patterns (Fall 2026)

## 1. Team Information

**Team ID:** [Enter Team ID]

**Team Members:**
| # | Name | Student ID |
|---|---|---|
| 1 | Salsabil Ali Mahmoud | 2300127 |
| 2 | Nour Khaled Mohy | 2300949 |
| 3 | Malak Ehab Mohamed | 2300620 |
| 4 | Mohamed Ibrahim El Noby | 2300625 |
| 5 | Zeyad Mohamed Abdelhamid | 2300707 |

## 2. Assigned Scenario

**Scenario:** D — Campus Facility Booking

**Description:**

This is a Software Design Patterns course project for a Java console application that reserves shared campus facilities such as study rooms, meeting rooms, and seminar halls. It demonstrates clean object-oriented design using six core design patterns (**MVC**, **Strategy**, **Observer**, **Command**, **State**, and **Decorator**) supported by **Facade** for subsystem integration.

## 3. Project Structure

```text
src/
└── smartcampus/
<<<<<<< HEAD
    ├── command/                  # Command Pattern (Booking Operations & Undo)
=======
    ├── Command/                  # Command Pattern (Booking Operations & Undo)
>>>>>>> c4859ab (README edited)
    │   ├── Command.java
    │   ├── CommandInvoker.java
    │   ├── BookSlotCommand.java
    │   ├── CancelBookingCommand.java
    │   └── CompleteBookingCommand.java
    │
<<<<<<< HEAD
    ├── model/                    # Domain Entities, State, Strategy, Observer & Decorator
    │
    ├── controller/               # FacilityBookingController (MVC Controller)
    │
    ├── view/                     # ConsoleBookingView (MVC View)
    │
    └── Main.java                 # Runnable End-to-End Demo Entry Point
```
=======
    ├── controller/               # MVC Controller
    │   └── BookingController.java
    │
    ├── decorator/                # Decorator Pattern (Facilities & Add-on Services)
    │   ├── Facility.java
    │   ├── BasicFacility.java
    │   ├── FacilityDecorator.java
    │   ├── AVEquipmentDecorator.java
    │   └── CateringServiceDecorator.java
    │
    ├── facade/                   # Facade Pattern (Unified System Entry Point)
    │   └── BookingSystemFacade.java
    │
    ├── model/                    # Domain Entities (MVC Model)
    │   ├── Booking.java
    │   ├── TimeSlot.java
    │   ├── User.java
    │   └── UserCategory.java
    │
    ├── observer/                 # Observer Pattern (Notifications & Audit Log)
    │   ├── BookingSubject.java
    │   ├── BookingObserver.java
    │   ├── BookingEventManager.java
    │   ├── BookingEventType.java
    │   ├── UserConfirmationNotifier.java
    │   └── AuditLogObserver.java
    │
    ├── state/                    # State Pattern (Booking Lifecycle Transitions)
    │   ├── BookingState.java
    │   ├── PendingState.java
    │   ├── ConfirmedState.java
    │   ├── CancelledState.java
    │   └── CompletedState.java
    │
    ├── strategy/                 # Strategy Pattern (Interchangeable Booking Policies)
    │   ├── BookingPolicy.java
    │   ├── StudentDurationLimitPolicy.java
    │   └── FacultyPriorityPolicy.java
    │
    ├── view/                     # MVC View
    │   └── ConsoleView.java
    │
    └── Main.java                 # Runnable End-to-End Demo & Interactive Entry Point
```

>>>>>>> c4859ab (README edited)
## 4. Java Version

Environment: Java (JDK 17+ / NetBeans Ant Project)

## 5. Run Instructions

Follow these steps to run the project:

1. Clone or download the project repository.
2. Open the project in your preferred Java IDE (NetBeans / IntelliJ / VS Code).
3. Ensure that JDK 17+ is installed and configured.
4. Allow the IDE to index and build the project.
5. Navigate to the main application class: `Main.java` in the `smartcampus` package.
6. Run the `main()` method.
7. View the automated demonstration output first, then use the interactive console menu to test features.

### Running Through the Terminal

If running without an IDE:

```bash
# Navigate to the project directory
cd [project-directory]

# Compile all Java source files
javac -d out src/smartcampus/*.java src/smartcampus/*/*.java

# Run the application
java -cp out smartcampus.Main
```

<<<<<<< HEAD
=======
*(Note: If your `smartcampus/` folder is at the repository root instead of inside `src/`, replace `src/smartcampus/` with `smartcampus/`.)*
>>>>>>> c4859ab (README edited)

## 6. Demonstration Sequence

The following sequence describes the exact order used to demonstrate the application's features and implemented design patterns.

| Step | Feature / Pattern | Demonstration |
|---|---|---|
| 1 | Application Startup & Facade Initialization | Launch `smartcampus.Main` to initialize `BookingSystemFacade`, `CommandInvoker`, `BookingEventManager`, `UserConfirmationNotifier`, and `AuditLogObserver`, and seed sample users (`U01` Sara as `STUDENT`, `U02` Dr. Noha as `FACULTY`, `U03` Omar as `STAFF`), time slots, and facilities. |
| 2 | Decorator Pattern | Configure `BasicFacility` (`Study Room A`) and a decorated facility (`Seminar Hall B` wrapped with `AVEquipmentDecorator` and `CateringServiceDecorator`). Display facility details, capacities, hourly rates, and available slots. |
| 3 | Strategy Pattern | Execute bookings under `StudentDurationLimitPolicy` and `FacultyPriorityPolicy` (and switch policies via menu option `7`), showing a valid 2-hour student booking (`SUCCESS`) and a rejected 3-hour student booking exceeding the limit (`REJECTED`). |
| 4 | Command & State Patterns | Run `BookSlotCommand`, `CancelBookingCommand`, and `CompleteBookingCommand` through `CommandInvoker` while enforcing booking state rules (`ConfirmedState`, `CancelledState`, `CompletedState`). Attempt to cancel a completed booking (`REJECTED`) and call `invoker.undoLast()` / menu option `8` to show completed bookings cannot be undone. |
| 5 | Observer Pattern | Trigger `CREATED`, `CANCELLED`, and `COMPLETED` booking events via `BookingSystemFacade` and observe independent notifications printed by `UserConfirmationNotifier` and `AuditLogObserver`. |
| 6 | MVC & Invalid Operation Handling | Interact with `ConsoleView` and `BookingController` (options `1`–`8`) to register users, browse facilities/slots, book slots, cancel/complete bookings, view user bookings, switch policies, and undo actions—including invalid cases such as conflicting slots, excessive capacity, and invalid menu inputs. |
| 7 | Final Output | Review the updated booking statuses, released time slots after cancellation, per-user booking lists, and exit cleanly using option `0`. |

### Demonstration Notes

- Demonstrate the patterns in the sequence listed above.
- Explain the purpose of each pattern during its demonstration.
- Show how the implemented classes interact to achieve the intended functionality.
- Demonstrate the application's main features using Scenario D (Campus Facility Booking).
- Ensure the application compiles and runs successfully before beginning the demonstration.

---

## Team Members and Task Distribution

| Member | Core Technical Responsibilities | Design Patterns & Domain Logic | Deliverables & Demo Responsibilities |
|---|---|---|---|
| **Member 1** – Core Model & Lifecycle | Implement `Facility`, `TimeSlot`, `User`, and `Booking` entities, in-memory repository, and sample data. | **State Pattern:** Manage slot and booking lifecycles and prevent invalid state transitions (e.g., double-booking or completing a cancelled slot). | Draft the Problem Overview and State/Model mapping for the Design Report. Explain the domain model and state rules during Q&A. |
| **Member 2** – Policies & Validation | Implement the policy engine, user categories (Student, Faculty/Staff), capacity checks, and rule validation. | **Strategy Pattern:** Implement interchangeable booking policies, including maximum duration, priority, and advance-window rules. | Own the UML Class Diagram, combining all members' class designs into one diagram showing MVC and all six patterns. Demonstrate policy switching during the live demo. |
| **Member 3** – Operations & Execution | Implement core booking operations: creation, cancellation, completion, and listing user bookings. | **Command Pattern:** Encapsulate booking actions using `BookSlotCommand`, `CancelBookingCommand`, and `CompleteBookingCommand`, with execution and rejection handling. | Own the project structure, `Main` runnable demo script, and end-to-end build verification. Explain command execution during Q&A. |
| **Member 4** – UI & Control Flow | Implement the console UI and menus, input parsing, and controller routing between user input and the backend. | **MVC Pattern:** Enforce strict separation between the Model, Console View, and Controller. | Own the README (team information, Java version, run instructions, and exact demonstration sequence). Walk through the UI-to-Controller flow during the demo. |
<<<<<<< HEAD
| **Member 5** – Events, Integration & QA | Implement event listeners (`ConfirmationNotifier`, `AuditLogObserver`), subsystem wiring, and edge-case/invalid-input test scenarios. | **Observer Pattern + Facade Pattern:** Trigger independent reactions to booking changes and provide a clean `BookingSystemFacade` entry point for the Controller. | Compile and finalize the 3–5 page Design Report, collecting pattern write-ups from everyone. Run failure and invalid-case scenarios during the live demo. |
=======
| **Member 5** – Events, Integration & QA | Implement event listeners (`UserConfirmationNotifier`, `AuditLogObserver`), subsystem wiring, and edge-case/invalid-input test scenarios. | **Observer Pattern + Facade Pattern:** Trigger independent reactions to booking changes and provide a clean `BookingSystemFacade` entry point for the Controller. | Compile and finalize the 3–5 page Design Report, collecting pattern write-ups from everyone. Run failure and invalid-case scenarios during the live demo. |
>>>>>>> c4859ab (README edited)
