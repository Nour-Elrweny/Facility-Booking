package smartcampus;
import java.util.List;
import smartcampus.Command.BookSlotCommand;
import smartcampus.Command.CancelBookingCommand;
import smartcampus.Command.CommandInvoker;
import smartcampus.Command.CompleteBookingCommand;
import smartcampus.decorator.BasicFacility;
import smartcampus.decorator.Facility;
import smartcampus.facade.BookingSystemFacade;
import smartcampus.model.TimeSlot;
import smartcampus.model.User;
import smartcampus.model.UserCategory;
import smartcampus.strategy.BookingPolicy;
import smartcampus.strategy.FacultyPriorityPolicy;
import smartcampus.strategy.StudentDurationLimitPolicy;



public class Main {
    public static void main(String[] args) {
        BookingSystemFacade facade = new BookingSystemFacade();
        CommandInvoker invoker = facade.getInvoker();

        User u1 = new User("U01", "Sara", UserCategory.STUDENT);
        User u2 = new User("U02", "Dr. Noha", UserCategory.FACULTY);
        facade.registerUser(u1.getUserId(), u1.getName(), u1.getCategory());
        facade.registerUser(u2.getUserId(), u2.getName(), u2.getCategory());

        TimeSlot slot1 = new TimeSlot("2026-12-16", "09:00", "11:00");
        TimeSlot slot2 = new TimeSlot("2026-12-16", "12:00", "14:00");
        TimeSlot threeHours = new TimeSlot("2026-12-20", "09:00", "12:00");

        BasicFacility f1 = new BasicFacility("F01", "Study Room", "STUDY_ROOM", 6, 5.0);
        f1.addTimeSlot(slot1);
        f1.addTimeSlot(slot2);
        f1.addTimeSlot(threeHours);

        BasicFacility f2 = new BasicFacility("F02", "Meeting Room", "MEETING_ROOM", 15, 10.0);
        f2.addTimeSlot(new TimeSlot("2026-12-16", "12:00", "14:00"));

        facade.addFacility(f1);
        facade.addFacility(f2);

        List<User> users = List.of(u1, u2);
        List<Facility> facilities = List.of(f1, f2);

        BookingPolicy studentPolicy = new StudentDurationLimitPolicy(users, facilities);
        BookingPolicy facultyPolicy = new FacultyPriorityPolicy(users, facilities);

        // 1. Valid booking under StudentDurationLimitPolicy (2 hours)
        invoker.executeCommand(new BookSlotCommand(facade, "U01", "F01", slot1, 4, studentPolicy));

        // 2. Policy rejection test (3 hours > 2-hour student limit)
        invoker.executeCommand(new BookSlotCommand(facade, "U01", "F01", threeHours, 3, studentPolicy));

        // 3. Overlapping / already booked slot rejection test
        invoker.executeCommand(new BookSlotCommand(facade, "U02", "F01", slot1, 3, facultyPolicy));

        // 4. Valid booking under FacultyPriorityPolicy
        invoker.executeCommand(new BookSlotCommand(facade, "U02", "F02", f2.getFreeSlots().get(0), 10, facultyPolicy));

        // 5. Cancel BK-1 -> slot1 becomes available again
        invoker.executeCommand(new CancelBookingCommand(facade, "BK-1"));

        // 6. Re-book slot1 after cancellation
        invoker.executeCommand(new BookSlotCommand(facade, "U02", "F01", slot1, 4, facultyPolicy));

        // 7. Complete BK-2, then try invalid cancel on completed booking
        invoker.executeCommand(new CompleteBookingCommand(facade, "BK-2"));
        invoker.executeCommand(new CancelBookingCommand(facade, "BK-2"));

        // 8. Undo last command
        invoker.undoLast();

        System.out.println("\nU01 Bookings count: " + facade.getUserBookings("U01").size());
        System.out.println("U02 Bookings count: " + facade.getUserBookings("U02").size());
    }
}