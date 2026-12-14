package smartcampus.Command;

// TODO [Member 1]: Change stub import to real receiver/model/facade import
import smartcampus.stubs.BookingReceiverStub;

public class CancelBookingCommand implements Command {
    // TODO [Member 1 / Member 5]: Swap BookingReceiverStub for real receiver/facade type
    private final BookingReceiverStub receiver;
    private final String bookingId;
    private boolean didCancel = false;

    public CancelBookingCommand(BookingReceiverStub receiver, String bookingId) {
        this.receiver = receiver;
        this.bookingId = bookingId;
    }

    @Override
    public boolean execute() {
        // TODO [Member 1]: Call final cancel method on receiver/model
        didCancel = receiver.cancelBooking(bookingId);
        return didCancel;
    }

    @Override
    public void undo() {
        if (!didCancel) {
            throw new IllegalStateException("Cannot undo an unsuccessful cancellation.");
        }
        // TODO [Member 1]: Replace with real reconfirm/restore method if supported
        receiver.reconfirmBooking(bookingId);
    }

    @Override
    public String getDescription() {
        return "CancelBookingCommand[bookingId=" + bookingId + "]";
    }
}