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
        cancelled = facade.cancelBooking(bookingId);
        return cancelled;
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