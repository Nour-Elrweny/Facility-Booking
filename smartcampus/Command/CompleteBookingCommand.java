package smartcampus.Command;

import smartcampus.facade.BookingSystemFacade;

public class CompleteBookingCommand implements Command {
    private final BookingSystemFacade facade;
    private final String bookingId;

    public CompleteBookingCommand(BookingSystemFacade facade, String bookingId) {
        this.facade = facade;
        this.bookingId = bookingId;
    }

    @Override
    public boolean execute() {
        return facade.completeBooking(bookingId);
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