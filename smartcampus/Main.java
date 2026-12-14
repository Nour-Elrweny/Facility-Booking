package smartcampus;

import smartcampus.Command.*;
// TODO [Member 1 & Member 2]: Replace stub imports with real classes once ready
import smartcampus.stubs.*;

public class Main {
    public static void main(String[] args) {
        // TODO [Member 4 & Member 5]: Wire real MVC Controller/View and Observers/Facade here
        BookingReceiverStub receiver = new BookingReceiverStub();
        CommandInvoker invoker = new CommandInvoker();

        // TODO [Member 2]: Replace anonymous policies with real Strategy classes
        BookingPolicy twoHourLimit = new BookingPolicy() {
            @Override
            public boolean isAllowed(String userId, String facilityId, TimeSlot slot, int attendees) {
                return attendees <= 6; // temporary stub check
            }
            @Override
            public String getPolicyName() { return "StudentDurationLimitPolicy(Stub)"; }
        };

        BookingPolicy facultyPolicy = new BookingPolicy() {
            @Override
            public boolean isAllowed(String userId, String facilityId, TimeSlot slot, int attendees) {
                return true;
            }
            @Override
            public String getPolicyName() { return "FacultyPriorityPolicy(Stub)"; }
        };

        TimeSlot slot1 = new TimeSlot("2026-12-16", "09:00", "11:00");
        TimeSlot slot2 = new TimeSlot("2026-12-16", "12:00", "14:00");

        // 1. Valid booking under Policy 1
        BookSlotCommand book1 = new BookSlotCommand(receiver, "U01", "F01", slot1, 4, twoHourLimit);
        invoker.executeCommand(book1);

        // 2. Policy rejection test (exceeds stub capacity limit of 6)
        invoker.executeCommand(new BookSlotCommand(receiver, "U01", "F01", slot2, 8, twoHourLimit));

        // 3. Overlapping / unavailable slot rejection test
        invoker.executeCommand(new BookSlotCommand(receiver, "U02", "F01", slot1, 3, facultyPolicy));

        // 4. Valid booking under Policy 2
        invoker.executeCommand(new BookSlotCommand(receiver, "U02", "F02", slot2, 10, facultyPolicy));

        // 5. Cancel first booking -> slot1 becomes available again
        invoker.executeCommand(new CancelBookingCommand(receiver, "BK-1"));

        // 6. Re-book slot1 after cancellation
        invoker.executeCommand(new BookSlotCommand(receiver, "U02", "F01", slot1, 4, facultyPolicy));

        // 7. Complete booking BK-2, then try invalid cancel on completed booking
        invoker.executeCommand(new CompleteBookingCommand(receiver, "BK-2"));
        invoker.executeCommand(new CancelBookingCommand(receiver, "BK-2"));

        // 8. Undo last command
        invoker.undoLast();

        System.out.println("\nU01 Bookings count: " + receiver.listBookingsByUser("U01").size());
        System.out.println("U02 Bookings count: " + receiver.listBookingsByUser("U02").size());
    }
}