# Software Design Patterns – Project README
Course: CSE336s — Software Design Patterns (Fall 2026)

## 1. Team Information

**Team ID:** [Enter Team ID]

**Team Members:**
| # | Name | Student ID |
|---|---|---|
| 1 | [Salsabil Ali Mahmoud] | [2300127] |
| 2 | [Nour Khaled Mohy] | [2300949] |
| 3 | [Malak Ehab Mohamed] | [2300620] |
| 4 | [Mohamed Ibrahim El Noby] | [2300625] |
| 4 | [Zeyad Mohamed Abdelhamid] | [2300707] |


## 2. Assigned Scenario

**Scenario:** Facility Booking

**Description:**

This is a Software Design Patterns course project about a desktop application that reserves shared campus facilities, such as study rooms, meeting rooms, or sports courts.

## 3. Project Structure

```text
src/
└── smartcampus/
    ├── command/                  # Command Pattern (Booking Operations & Undo)
    │   ├── Command.java
    │   ├── CommandInvoker.java
    │   ├── BookSlotCommand.java
    │   ├── CancelBookingCommand.java
    │   └── CompleteBookingCommand.java
    │
    ├── model/                    # Domain Entities, State, Strategy, Observer & Decorator
    │
    ├── controller/               # FacilityBookingController (MVC Controller)
    │
    ├── view/                     # ConsoleBookingView (MVC View)
    │
    └── Main.java                 # Runnable End-to-End Demo Entry Point
```
## 4. Java Version

Environment: Java (JDK 17+ / NetBeans Ant Project)

## 5. Run Instructions

Follow these steps to run the project:

1. Clone or download the project repository.
2. Open the project in your preferred Java IDE.
3. Ensure that the required JDK version is installed and configured.
4. Allow the IDE to load and resolve project dependencies, if applicable.
5. Navigate to the main application class: `[Main.java]` in the **smartcampus** folder.
6. Run the `main()` method.
7. Follow the application instructions to interact with the implemented features.

### Running Through the Terminal

If running without an IDE:

```bash
# Navigate to the project directory
cd [project-directory]

# Compile the source files
javac -d out src/*.java

# Run the application
java -cp out [MainClassName]
```


## 6. Demonstration Sequence

The following sequence describes the exact order used to demonstrate the application's features and implemented design patterns.

| Step | Feature / Pattern | Demonstration |
|---|---|---|
| 1 | Application Startup | Launch the application. |
| 2 | [Pattern 1] | [Describe how it is demonstrated.] |
| 3 | [Pattern 2] | [Describe how it is demonstrated.] |
| 4 | [Pattern 3] | [Describe how it is demonstrated.] |
| 5 | [Feature 1] | [Describe the feature demonstration.] |
| 6 | [Feature 2] | [Describe the feature demonstration.] |
| 7 | Final Output | Show the final application output and results. |

### Demonstration Notes

- Demonstrate the patterns in the sequence listed above.
- Explain the purpose of each pattern during its demonstration.
- Show how the implemented classes interact to achieve the intended functionality.
- Demonstrate the application's main features using the assigned scenario.
- Ensure the application runs successfully before beginning the demonstration.

---

### Table of Content

## Team Members and Task Distribution

| Member | Core Technical Responsibilities | Design Patterns & Domain Logic | Deliverables & Demo Responsibilities |
|---|---|---|---|
| **Member 1** – Core Model & Lifecycle | Implement `Facility`, `TimeSlot`, `User`, and `Booking` entities, in-memory repository, and sample data. | **State Pattern:** Manage slot and booking lifecycles and prevent invalid state transitions (e.g., double-booking or completing a cancelled slot). | Draft the Problem Overview and State/Model mapping for the Design Report. Explain the domain model and state rules during Q&A. |
| **Member 2** – Policies & Validation | Implement the policy engine, user categories (Student, Faculty/Club), capacity checks, and rule validation. | **Strategy Pattern:** Implement interchangeable booking policies, including maximum duration, priority, and advance-window rules. | Own the UML Class Diagram, combining all members' class designs into one diagram showing MVC and all six patterns. Demonstrate policy switching during the live demo. |
| **Member 3** – Operations & Execution | Implement core booking operations: creation, cancellation, completion, and listing user bookings. | **Command Pattern:** Encapsulate booking actions using `BookSlotCommand`, `CancelBookingCommand`, and `CompleteBookingCommand`, with execution and rejection handling. | Own the NetBeans project structure, `Main` runnable demo script, and end-to-end build verification. Explain command execution during Q&A. |
| **Member 4** – UI & Control Flow | Implement the console UI and menus, input parsing, and controller routing between user input and the backend. | **MVC Pattern:** Enforce strict separation between the Model, Console View, and Controller. | Own the README (team information, Java version, run instructions, and exact demonstration sequence). Walk through the UI-to-Controller flow during the demo. |
| **Member 5** – Events, Integration & QA | Implement event listeners (`ConfirmationNotifier`, `AuditLogObserver`), subsystem wiring, and edge-case/invalid-input test scenarios. | **Observer Pattern + Facade Pattern:** Trigger independent reactions to booking changes and provide a clean `BookingSystemFacade` entry point for the Controller. | Compile and finalize the 3–5 page Design Report, collecting pattern write-ups from everyone. Run failure and invalid-case scenarios during the live demo. |
