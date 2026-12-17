package smartcampus.Command;

import smartcampus.facade.BookingSystemFacade;
import smartcampus.model.Booking;
import smartcampus.state.ConfirmedState;

public class CancelBookingCommand implements Command {
    private final BookingSystemFacade facade;
    private final String bookingId;
    private boolean cancelled = false;

    public CancelBookingCommand(BookingSystemFacade facade, String bookingId) {
        this.facade = facade;
        this.bookingId = bookingId;
    }

    @Override
    public boolean execute() {
        Booking booking = facade.getBookingById(bookingId);
        if (booking == null) {
            throw new IllegalArgumentException("Booking not found: " + bookingId);
        }
        booking.cancel(); // Delegates to BookingState and frees slot
        cancelled = true;
        return true;
    }

    @Override
    public void undo() {
        if (!cancelled) {
            throw new IllegalStateException("Cannot undo an unsuccessful cancellation.");
        }
        Booking booking = facade.getBookingById(bookingId);
        if (booking == null || booking.getSlot() == null || !booking.getSlot().isAvailable()) {
            throw new IllegalStateException("Cannot undo cancellation.");
        }
        booking.getSlot().setAvailable(false);
        booking.setState(new ConfirmedState());
        cancelled = false;
    }

    @Override
    public String getDescription() {
        return "CancelBookingCommand[bookingId=" + bookingId + "]";
    }
}