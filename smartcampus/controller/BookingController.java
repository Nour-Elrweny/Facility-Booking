package smartcampus.controller;

import java.util.List;
import smartcampus.Command.BookSlotCommand;
import smartcampus.Command.CancelBookingCommand;
import smartcampus.Command.CompleteBookingCommand;
import smartcampus.decorator.Facility;
import smartcampus.facade.BookingSystemFacade;
import smartcampus.model.Booking;
import smartcampus.model.TimeSlot;
import smartcampus.model.User;
import smartcampus.model.UserCategory;
import smartcampus.strategy.BookingPolicy;
import smartcampus.view.ConsoleView;

public class BookingController {
    private final BookingSystemFacade facade;
    private final ConsoleView view;
    private final List<BookingPolicy> policies;

    public BookingController(BookingSystemFacade facade,
                             ConsoleView view,
                             List<BookingPolicy> policies) {
        this.facade = facade;
        this.view = view;
        this.policies = policies;
    }

    public void start() {
        while (true) {
            view.showMenu();
            view.displayMessage("Choose an option: ");
            if (!view.hasInput()) {
                view.displayMessage("Input stream closed. Exiting.");
                return;
            }

            String option = view.readInput("");
            try {
                switch (option) {
                    case "1": {
                        String id = view.readInput("User ID: ");
                        String name = view.readInput("Name: ");
                        String category = view.readInput("Category (STUDENT/FACULTY/STAFF): ");
                        UserCategory role = parseCategory(category);
                        handleRegisterUser(id, name, role);
                        break;
                    }
                    case "2":
                        handleViewFacilities();
                        break;
                    case "3": {
                        String userId = view.readInput("User ID: ");
                        String facilityId = view.readInput("Facility ID: ");
                        String slotId = view.readInput("Slot ID: ");
                        String input = view.readInput("Number of attendees: ");
                        if (!input.matches("[0-9]{1,9}")) {
                            view.displayMessage("Invalid number of attendees.");
                            break;
                        }
                        int attendees = Integer.parseInt(input);
                        handleBookFacility(userId, facilityId, slotId, attendees);
                        break;
                    }
                    case "4": {
                        String bookingId = view.readInput("Booking ID: ");
                        handleCancelBooking(bookingId);
                        break;
                    }
                    case "5": {
                        String bookingId = view.readInput("Booking ID: ");
                        handleCompleteBooking(bookingId);
                        break;
                    }
                    case "6": {
                        String userId = view.readInput("User ID: ");
                        handleViewUserBookings(userId);
                        break;
                    }
                    case "7":
                        choosePolicy();
                        break;
                    case "8":
                        handleUndoLast();
                        break;
                    case "0":
                        view.displayMessage("Goodbye.");
                        return;
                    default:
                        view.displayMessage("Invalid menu option.");
                }
            } catch (IllegalArgumentException | IllegalStateException ex) {
                view.displayError(ex.getMessage());
            }
        }
    }

    private UserCategory parseCategory(String category) {
        if (category == null) {
            throw new IllegalArgumentException("Invalid user category.");
        }
        if (category.equalsIgnoreCase("STUDENT")) {
            return UserCategory.STUDENT;
        }
        if (category.equalsIgnoreCase("FACULTY")) {
            return UserCategory.FACULTY;
        }
        if (category.equalsIgnoreCase("STAFF")) {
            return UserCategory.STAFF;
        }
        throw new IllegalArgumentException("Invalid user category.");
    }

    public void handleRegisterUser(String id, String name, UserCategory role) {
        if (id == null || id.isBlank() || name == null || name.isBlank()) {
            view.displayMessage("User ID and name cannot be empty.");
            return;
        }
        facade.registerUser(id, name, role);
        view.displayMessage("User registered successfully.");
    }

    public void handleViewFacilities() {
        List<Facility> facilities = facade.getAllFacilities();
        view.displayFacilities(facilities);
        for (Facility facility : facilities) {
            List<TimeSlot> slots = facade.getAvailableSlots(facility.getId());
            view.displayAvailableSlots(facility, slots);
        }
    }

    public void handleBookFacility(String userId, String facilityId, String slotId, int attendees) {
        if (attendees <= 0) {
            view.displayMessage("Attendees must be positive.");
            return;
        }

        List<TimeSlot> freeSlots = facade.getAvailableSlots(facilityId);
        TimeSlot matchedSlot = null;
        for (TimeSlot slot : freeSlots) {
            if (slot.getId().equalsIgnoreCase(slotId.trim())) {
                matchedSlot = slot;
                break;
            }
        }

        if (matchedSlot == null) {
            throw new IllegalArgumentException("Available slot not found matching: " + slotId);
        }

        boolean ok = facade.getInvoker().executeCommand(new BookSlotCommand(
                facade, userId, facilityId, matchedSlot, attendees, null));
        view.displayMessage(ok ? "Booking created." : "Booking failed.");
    }

    public void handleCancelBooking(String bookingId) {
        boolean ok = facade.getInvoker().executeCommand(
                new CancelBookingCommand(facade, bookingId));
        if (ok) {
            view.displayMessage("Booking cancelled successfully.");
        } else {
            view.displayMessage("Booking could not be cancelled.");
        }
    }

   public void handleCompleteBooking(String bookingId) {
        boolean ok = facade.getInvoker().executeCommand(
                new CompleteBookingCommand(facade, bookingId));
        if (ok) {
            view.displayMessage("Booking completed successfully.");
        } else {
            view.displayMessage("Booking could not be completed.");
        }
    }

    public void handleViewUserBookings(String userId) {
        User user = facade.getUserById(userId);
        if (user == null) {
            view.displayMessage("User not found.");
            return;
        }
        List<Booking> bookings = facade.getUserBookings(userId);
        view.displayUserBookings(user, bookings);
    }

    public void handleSwitchPolicy(BookingPolicy policy) {
        if (policy == null) {
            view.displayMessage("Invalid booking policy.");
            return;
        }
        facade.setBookingPolicy(policy);
        view.displayMessage("Booking policy switched to: " + policy.getPolicyName());
    }

    public void handleUndoLast() {
        boolean undone = facade.getInvoker().undoLast();
        view.displayMessage(undone ? "Last command undone." : "Nothing was undone.");
    }

    private void choosePolicy() {
        if (policies == null || policies.isEmpty()) {
            view.displayMessage("No booking policies configured.");
            return;
        }
        for (int i = 0; i < policies.size(); i++) {
            BookingPolicy policy = policies.get(i);
            view.displayMessage((i + 1) + ". " + policy.getPolicyName());
        }
        String input = view.readInput("Choose policy: ");
        if (!input.matches("[0-9]{1,9}")) {
            view.displayMessage("Invalid policy selection.");
            return;
        }
        int choice = Integer.parseInt(input);
        if (choice < 1 || choice > policies.size()) {
            view.displayMessage("Invalid policy selection.");
            return;
        }
        handleSwitchPolicy(policies.get(choice - 1));
    }
}