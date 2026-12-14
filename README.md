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


    ```mermaid
classDiagram
    direction TB

    class Main {
        +main(args: String[]) void
    }

    class FacilityBookingController {
        -model: BookingSystemModel
        -view: ConsoleBookingView
        -invoker: CommandInvoker
        +handleBrowseFacilities() void
        +handleCreateBooking(userId: String, facilityId: String, slot: TimeSlot, attendees: int, policy: BookingPolicy) String
        +handleCancelBooking(bookingId: String) boolean
        +handleCompleteBooking(bookingId: String) boolean
        +handleListUserBookings(userId: String) void
    }

    class CommandInvoker {
        -history: Deque~Command~
        +executeCommand(command: Command) boolean
        +undoLast() boolean
        +getHistorySize() int
    }

    class Command {
        <<interface>>
        +execute() boolean
        +undo() void
        +getDescription() String
    }

    class BookSlotCommand {
        -model: BookingSystemModel
        -userId: String
        -facilityId: String
        -slot: TimeSlot
        -attendees: int
        -policy: BookingPolicy
        -createdBooking: Booking
        +execute() boolean
        +undo() void
        +getDescription() String
    }

    class CancelBookingCommand {
        -model: BookingSystemModel
        -bookingId: String
        -executed: boolean
        +execute() boolean
        +undo() void
        +getDescription() String
    }

    class CompleteBookingCommand {
        -model: BookingSystemModel
        -bookingId: String
        +execute() boolean
        +undo() void
        +getDescription() String
    }

    class BookingSystemModel {
        <<Receiver>>
        +bookSlot(userId: String, facilityId: String, slot: TimeSlot, attendees: int, policy: BookingPolicy) Booking
        +cancelBooking(bookingId: String) boolean
        +completeBooking(bookingId: String) boolean
        +reconfirmBooking(bookingId: String) boolean
        +getBookingsByUser(userId: String) List~Booking~
    }

    Main ..> FacilityBookingController : initializes & runs demo
    Main ..> CommandInvoker : creates & triggers undoLast()
    FacilityBookingController o--> CommandInvoker : dispatches via
    FacilityBookingController ..> BookSlotCommand : instantiates
    FacilityBookingController ..> CancelBookingCommand : instantiates
    FacilityBookingController ..> CompleteBookingCommand : instantiates
    CommandInvoker o--> "*" Command : executes & stores history
    Command <|.. BookSlotCommand
    Command <|.. CancelBookingCommand
    Command <|.. CompleteBookingCommand
    BookSlotCommand --> BookingSystemModel : receiver
    CancelBookingCommand --> BookingSystemModel : receiver
    CompleteBookingCommand --> BookingSystemModel : receiver