package smartcampus;

import java.util.List;
import smartcampus.Command.BookSlotCommand;
import smartcampus.Command.CancelBookingCommand;
import smartcampus.Command.CommandInvoker;
import smartcampus.Command.CompleteBookingCommand;
import smartcampus.controller.BookingController;
import smartcampus.decorator.AVEquipmentDecorator;
import smartcampus.decorator.BasicFacility;
import smartcampus.decorator.CateringServiceDecorator;
import smartcampus.decorator.Facility;
import smartcampus.facade.BookingSystemFacade;
import smartcampus.model.TimeSlot;
import smartcampus.model.UserCategory;
import smartcampus.strategy.BookingPolicy;
import smartcampus.strategy.FacultyPriorityPolicy;
import smartcampus.strategy.StudentDurationLimitPolicy;
import smartcampus.view.ConsoleView;

public class Main {
    public static void main(String[] args) {
        BookingSystemFacade facade = new BookingSystemFacade();
        CommandInvoker invoker = facade.getInvoker();
        ConsoleView view = new ConsoleView();

        // 1. Seed sample users
        facade.registerUser("U01", "Sara", UserCategory.STUDENT);
        facade.registerUser("U02", "Dr. Noha", UserCategory.FACULTY);
        facade.registerUser("U03", "Omar", UserCategory.STAFF);

        // 2. Seed time slots
        TimeSlot slotMorning = new TimeSlot("2026-12-18", "09:00", "11:00");
        TimeSlot slotMidday = new TimeSlot("2026-12-18", "12:00", "14:00");
        TimeSlot slotThreeHours = new TimeSlot("2026-12-18", "14:00", "17:00");

        // 3. Seed base & decorated facilities (Decorator pattern)
        BasicFacility studyRoomBase = new BasicFacility("F01", "Study Room A", "STUDY_ROOM", 6, 5.0);
        studyRoomBase.addTimeSlot(slotMorning);
        studyRoomBase.addTimeSlot(slotThreeHours);

        Facility hallDecorated = new CateringServiceDecorator(
                new AVEquipmentDecorator(
                        new BasicFacility("F02", "Seminar Hall B", "SEMINAR_HALL", 30, 20.0),
                        10.0),
                15.0);
        hallDecorated.addTimeSlot(slotMidday);

        facade.addFacility(studyRoomBase);
        facade.addFacility(hallDecorated);

        // 4. Configure policies (Strategy pattern)
        List<BookingPolicy> policies = List.of(
                new StudentDurationLimitPolicy(facade.getAllUsers(), facade.getAllFacilities()),
                new FacultyPriorityPolicy(facade.getAllUsers(), facade.getAllFacilities())
        );
        BookingPolicy studentPolicy = policies.get(0);
        BookingPolicy facultyPolicy = policies.get(1);

        // 5. Reproducible scripted demonstration of core flows & invalid cases
        System.out.println("=== Automated Scenario D Demonstration ===");
        invoker.executeCommand(new BookSlotCommand(facade, "U01", "F01", slotMorning, 4, studentPolicy));
        invoker.executeCommand(new BookSlotCommand(facade, "U01", "F01", slotThreeHours, 3, studentPolicy));
        invoker.executeCommand(new BookSlotCommand(facade, "U02", "F01", slotMorning, 3, facultyPolicy));
        invoker.executeCommand(new BookSlotCommand(facade, "U02", "F02", slotMidday, 12, facultyPolicy));
        invoker.executeCommand(new CancelBookingCommand(facade, "BK-1"));
        invoker.executeCommand(new BookSlotCommand(facade, "U02", "F01", slotMorning, 4, facultyPolicy));
        invoker.executeCommand(new CompleteBookingCommand(facade, "BK-2"));
        invoker.executeCommand(new CancelBookingCommand(facade, "BK-2"));
        invoker.undoLast();

        // 6. Hand control to MVC Controller + ConsoleView
        BookingController controller = new BookingController(facade, view, policies);
        controller.start();
    }
}