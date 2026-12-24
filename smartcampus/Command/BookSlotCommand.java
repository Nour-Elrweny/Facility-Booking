package smartcampus.Command;

import smartcampus.facade.BookingSystemFacade;
import smartcampus.model.Booking;
import smartcampus.model.TimeSlot;
import smartcampus.strategy.BookingPolicy;

public class BookSlotCommand implements Command {
    private final BookingSystemFacade facade;
    private final String userId;
    private final String facilityId;
    private final TimeSlot slot;
    private final int attendees;
    private final BookingPolicy policy;
    private Booking createdBooking;

    public BookSlotCommand(BookingSystemFacade facade,
                           String userId,
                           String facilityId,
                           TimeSlot slot,
                           int attendees,
                           BookingPolicy policy) {
        this.facade = facade;
        this.userId = userId;
        this.facilityId = facilityId;
        this.slot = slot;
        this.attendees = attendees;
        this.policy = policy;
    }

    @Override
    public boolean execute() {
        BookingPolicy previous = facade.getBookingPolicy();
        if (policy != null) facade.setBookingPolicy(policy);
        try {
            createdBooking = facade.bookFacility(userId, facilityId, slot, attendees);
            return createdBooking != null;
        } finally {
            facade.setBookingPolicy(previous);
        }
    }

    @Override
    public void undo() {
        if (createdBooking == null) {
            throw new IllegalStateException("No booking created to undo.");
        }
        facade.cancelBooking(createdBooking.getBookingId());
    }

    @Override
    public String getDescription() {
        String policyName = (policy != null) ? policy.getPolicyName() : "DEFAULT";
        return "BookSlotCommand[user=" + userId + ", facility=" + facilityId
                + ", slot=" + slot + ", attendees=" + attendees + ", policy=" + policyName + "]";
    }
}