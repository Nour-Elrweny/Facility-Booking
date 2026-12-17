package smartcampus.Command;

import smartcampus.facade.BookingSystemFacade;
import smartcampus.model.Booking;

public class CompleteBookingCommand implements Command {
    private final BookingSystemFacade facade;
    private final String bookingId;

    public CompleteBookingCommand(BookingSystemFacade facade, String bookingId) {
        this.facade = facade;
        this.bookingId = bookingId;
    }

    @Override
    public boolean execute() {
        Booking booking = facade.getBookingById(bookingId);
        if (booking == null) {
            throw new IllegalArgumentException("Booking not found: " + bookingId);
        }
        booking.complete(); // Delegates to BookingState
        return true;
    }

    @Override
    public void undo() {
        throw new IllegalStateException("Completed bookings cannot be undone.");
    }

    @Override
    public String getDescription() {
        return "CompleteBookingCommand[bookingId=" + bookingId + "]";
    }
}