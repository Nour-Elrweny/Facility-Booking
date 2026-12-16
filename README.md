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

## 3. Java Version

Environment: Java (JDK 17+ / NetBeans Ant Project)

## 4. Run Instructions

Follow these steps to run the project:

1. Clone or download the project repository.
2. Open the project in your preferred Java IDE.
3. Ensure that the required JDK version is installed and configured.
4. Allow the IDE to load and resolve project dependencies, if applicable.
5. Navigate to the main application class: `[MainClassName.java]`.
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

## 5. Project Structure

The project follows a modular package structure, separating commands, domain models, controllers, and views.

src/
└── smartcampus/
    ├── command/                  # Command Pattern: Booking Operations & Undo
    │   ├── Command.java
    │   ├── CommandInvoker.java
    │   ├── BookSlotCommand.java
    │   ├── CancelBookingCommand.java
    │   └── CompleteBookingCommand.java
    │
    ├── model/                    # Domain Entities and Design Patterns
    │                               # State, Strategy, Observer & Decorator
    │
    ├── controller/               # MVC Controller
    │   └── FacilityBookingController.java
    │
    ├── view/                     # MVC View
    │   └── ConsoleBookingView.java
    │
    └── Main.java                 # Application Entry Point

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

**Repository:** [Enter Repository URL]

**Team ID:** [Enter Team ID]