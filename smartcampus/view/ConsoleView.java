package smartcampus.view;

import java.util.List;
import java.util.Scanner;
import smartcampus.decorator.Facility;
import smartcampus.model.Booking;
import smartcampus.model.TimeSlot;
import smartcampus.model.User;

public class ConsoleView {
    private final Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        System.out.println("\n=== Smart Campus Booking System ===");
        System.out.println("1. Register user");
        System.out.println("2. View facilities and available slots");
        System.out.println("3. Book facility");
        System.out.println("4. Cancel booking");
        System.out.println("5. Complete booking");
        System.out.println("6. View user bookings");
        System.out.println("7. Switch booking policy");
        System.out.println("8. Undo last action");
        System.out.println("0. Exit");
    }

    public String readInput(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            return "";
        }
        return scanner.nextLine().trim();
    }

    public boolean hasInput() {
        return scanner.hasNextLine();
    }

    public void displayFacilities(List<Facility> facilities) {
        if (facilities == null || facilities.isEmpty()) {
            displayMessage("No facilities found.");
            return;
        }
        for (Facility facility : facilities) {
            System.out.println(facility.getId() + " - " + facility.getName()
                    + " (Cap: " + facility.getCapacity()
                    + ", Rate: $" + facility.getBaseHourlyRate() + "/hr)");
        }
    }

    public void displayAvailableSlots(Facility facility, List<TimeSlot> slots) {
        System.out.println("Available slots for " + facility.getName() + ":");
        boolean found = false;
        for (TimeSlot slot : slots) {
            if (slot.isAvailable()) {
                System.out.println("  " + slot);
                found = true;
            }
        }
        if (!found) {
            displayMessage("No available slots.");
        }
    }

    public void displayUserBookings(User user, List<Booking> bookings) {
        System.out.println("Bookings for " + user.getName() + ":");
        if (bookings == null || bookings.isEmpty()) {
            displayMessage("No bookings found.");
            return;
        }
        for (Booking booking : bookings) {
            System.out.println("  " + booking);
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }

    public void displayError(String error) {
        System.out.println("Error: " + error);
    }
}