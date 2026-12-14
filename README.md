# Smart Campus Services — Scenario D: Facility Booking
**Course:** CSE336s — Software Design Patterns (Fall 2026)  
**Scenario:** D — Campus Facility Booking (Study Rooms, Meeting Rooms, Sports Courts)  
**Environment:** Java (JDK 17+ / NetBeans Ant Project)

---

## Project Structure
```text
src/
└── smartcampus/
    ├── command/                  # [Member 3] Command Pattern (Booking Operations & Undo)
    │   ├── Command.java
    │   ├── CommandInvoker.java
    │   ├── BookSlotCommand.java
    │   ├── CancelBookingCommand.java
    │   └── CompleteBookingCommand.java
    ├── model/                    # Domain Entities, State, Strategy, Observer & Decorator
    ├── controller/               # FacilityBookingController (MVC Controller)
    ├── view/                     # ConsoleBookingView (MVC View)
    └── Main.java                 # [Member 3] Runnable End-to-End Demo Entry Point

