package smartcampus.controller;

import java.util.List;
import smartcampus.decorator.Facility;
import smartcampus.model.Booking;
import smartcampus.model.TimeSlot;
import smartcampus.model.User;
import smartcampus.model.UserCategory;
import smartcampus.strategy.BookingPolicy;
import smartcampus.view.ConsoleView;

public class BookingController {

    public interface Backend {

        void registerUser(User user);

        List<Facility> getFacilities();

        List<TimeSlot> getAvailableSlots(String facilityId);

        Booking bookFacility(String userId, String facilityId,
                             String slotId, int attendees);

        void cancelBooking(String bookingId);

        void completeBooking(String bookingId);

        User getUser(String userId);

        List<Booking> getUserBookings(String userId);

        void switchPolicy(BookingPolicy policy);
    }

    private final Backend backend;
    private final ConsoleView view;
    private final List<BookingPolicy> policies;

    public BookingController(Backend backend, ConsoleView view,
                             List<BookingPolicy> policies) {

        this.backend = backend;
        this.view = view;
        this.policies = policies;
    }

    public void start() {

        while (true) {

            view.showMenu();

            if (!view.hasInput()) { //just in case the input stream is closed, we exit gracefully
                view.displayMessage("Input stream closed. Exiting.");
                return;
            }

            String option = view.readInput("Choose an option: ");

            switch (option) {

                case "1": {
                    String id = view.readInput("User ID: ");
                    String name = view.readInput("Name: ");
                    String category = view.readInput(
                            "Category (STUDENT/FACULTY/STAFF): ");

                    UserCategory role;

                    if (category.equalsIgnoreCase("STUDENT")) {
                        role = UserCategory.STUDENT;
                    } else if (category.equalsIgnoreCase("FACULTY")) {
                        role = UserCategory.FACULTY;
                    } else if (category.equalsIgnoreCase("STAFF")) {
                        role = UserCategory.STAFF;
                    } else {
                        view.displayMessage("Invalid user category.");
                        break;
                    }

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

                    handleBookFacility(userId, facilityId,
                                       slotId, attendees);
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

                case "0":
                    view.displayMessage("Goodbye.");
                    return;

                default:
                    view.displayMessage("Invalid menu option.");
            }
        }
    }

    public void handleRegisterUser(String id, String name,
                                   UserCategory role) {

        if (id.isEmpty() || name.isEmpty()) {
            view.displayMessage("User ID and name cannot be empty.");
            return;
        }

        User user = new User(id, name, role);
        backend.registerUser(user);

        view.displayMessage("User registered successfully.");
    }

    public void handleViewFacilities() {

        List<Facility> facilities = backend.getFacilities();

        view.displayFacilities(facilities);

        for (Facility facility : facilities) {

            List<TimeSlot> slots =
                    backend.getAvailableSlots(facility.getId());

            view.displayAvailableSlots(facility, slots);
        }
    }

    public void handleBookFacility(String userId, String facilityId,
                                   String slotId, int attendees) {

        if (attendees <= 0) {
            view.displayMessage("Attendees must be positive.");
            return;
        }

        Booking booking = backend.bookFacility(
                userId, facilityId, slotId, attendees);

        if (booking == null) {
            view.displayMessage("Booking failed.");
            return;
        }

        view.displayMessage("Booking created: " + booking);
    }

    public void handleCancelBooking(String bookingId) {

        backend.cancelBooking(bookingId);

        view.displayMessage("Booking cancelled successfully.");
    }

    public void handleCompleteBooking(String bookingId) {

        backend.completeBooking(bookingId);

        view.displayMessage("Booking completed successfully.");
    }

    public void handleViewUserBookings(String userId) {

        User user = backend.getUser(userId);

        if (user == null) {
            view.displayMessage("User not found.");
            return;
        }

        List<Booking> bookings = backend.getUserBookings(userId);

        view.displayUserBookings(user, bookings);
    }

    public void handleSwitchPolicy(BookingPolicy policy) {

        if (policy == null) {
            view.displayMessage("Invalid booking policy.");
            return;
        }

        backend.switchPolicy(policy);

        view.displayMessage("Booking policy switched successfully.");
    }

    private void choosePolicy() {

        if (policies.isEmpty()) {
            view.displayMessage("No booking policies configured.");
            return;
        }

        for (int i = 0; i < policies.size(); i++) {

            BookingPolicy policy = policies.get(i);

            view.displayMessage(
                    (i + 1) + ". " + policy.getClass().getSimpleName());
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