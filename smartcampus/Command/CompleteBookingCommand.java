package smartcampus.Command;

// TODO [Member 1]: Change stub import to real receiver/model/facade import
import smartcampus.stubs.BookingReceiverStub;

public class CompleteBookingCommand implements Command {
    // TODO [Member 1 / Member 5]: Swap BookingReceiverStub for real receiver/facade type
    private final BookingReceiverStub receiver;
    private final String bookingId;

    public CompleteBookingCommand(BookingReceiverStub receiver, String bookingId) {
        this.receiver = receiver;
        this.bookingId = bookingId;
    }

    @Override
    public boolean execute() {
        // TODO [Member 1]: Call final complete method on receiver/model
        return receiver.completeBooking(bookingId);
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