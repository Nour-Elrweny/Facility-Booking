package smartcampus.Command;

// TODO [Member 1 & Member 2]: Change stub imports to real model/policy/facade imports
import smartcampus.stubs.Booking;
import smartcampus.stubs.BookingPolicy;
import smartcampus.stubs.BookingReceiverStub;
import smartcampus.stubs.TimeSlot;

public class BookSlotCommand implements Command {
    // TODO [Member 1 / Member 5]: Swap BookingReceiverStub for real receiver/facade type
    private final BookingReceiverStub receiver;
    private final String userId;
    private final String facilityId;
    private final TimeSlot slot;
    private final int attendees;
    private final BookingPolicy policy;

    private Booking createdBooking;

    public BookSlotCommand(BookingReceiverStub receiver,
                           String userId,
                           String facilityId,
                           TimeSlot slot,
                           int attendees,
                           BookingPolicy policy) {
        this.receiver = receiver;
        this.userId = userId;
        this.facilityId = facilityId;
        this.slot = slot;
        this.attendees = attendees;
        this.policy = policy;
    }

    @Override
    public boolean execute() {
        // TODO [Member 1 & Member 2]: Call final receiver/model booking method
        createdBooking = receiver.createBooking(userId, facilityId, slot, attendees, policy);
        return createdBooking != null;
    }

    @Override
    public void undo() {
        if (createdBooking == null) {
            throw new IllegalStateException("No booking created to undo.");
        }
        // TODO [Member 1]: Revert booking using final cancellation method
        receiver.cancelBooking(createdBooking.getBookingId());
    }

    @Override
    public String getDescription() {
        String policyLabel = (policy != null) ? policy.getPolicyName() : "NONE";
        return "BookSlotCommand[user=" + userId + ", facility=" + facilityId
                + ", slot=" + slot + ", attendees=" + attendees + ", policy=" + policyLabel + "]";
    }
}