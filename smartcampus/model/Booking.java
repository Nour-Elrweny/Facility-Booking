package smartcampus.model;

import smartcampus.decorator.Facility;
import smartcampus.state.BookingState;
import smartcampus.state.ConfirmedState;

public class Booking {
    private final String bookingId;
    private final String userId;
    private final String facilityId;
    private final User user;
    private final Facility facility;
    private final TimeSlot slot;
    private final int attendees;
    private BookingState state;

    public Booking(String bookingId, User user, Facility facility, TimeSlot slot) {
        this(bookingId, user, facility, slot, 1);
    }

    public Booking(String bookingId, User user, Facility facility, TimeSlot slot, int attendees) {
        if (slot == null || !slot.isAvailable()) {
            throw new IllegalStateException("Time slot is unavailable or already booked.");
        }
        this.bookingId = bookingId;
        this.user = user;
        this.facility = facility;
        this.userId = (user != null) ? user.getUserId() : null;
        this.facilityId = (facility != null) ? facility.getId() : null;
        this.slot = slot;
        this.attendees = attendees;
        this.slot.setAvailable(false);
        this.state = new ConfirmedState();
    }

    public Booking(String bookingId, String userId, String facilityId, TimeSlot slot, int attendees) {
        if (slot == null || !slot.isAvailable()) {
            throw new IllegalStateException("Time slot is unavailable or already booked.");
        }
        this.bookingId = bookingId;
        this.userId = userId;
        this.facilityId = facilityId;
        this.user = null;
        this.facility = null;
        this.slot = slot;
        this.attendees = attendees;
        this.slot.setAvailable(false);
        this.state = new ConfirmedState();
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getUserId() {
        return userId;
    }

    public String getFacilityId() {
        return facilityId;
    }

    public User getUser() {
        return user;
    }

    public Facility getFacility() {
        return facility;
    }

    public TimeSlot getSlot() {
        return slot;
    }

    public int getAttendees() {
        return attendees;
    }

    public BookingState getState() {
        return state;
    }

    public void setState(BookingState state) {
        this.state = state;
    }

    public String getStatus() {
        return state.getStatusName();
    }

    public void cancel() {
        state.cancel(this);
    }

    public void complete() {
        state.complete(this);
    }

    @Override
    public String toString() {
        String userLabel = (user != null) ? user.getName() : userId;
        String facilityLabel = (facility != null) ? facility.getName() : facilityId;
        return "Booking[" + bookingId + "] User=" + userLabel
                + ", Facility=" + facilityLabel + ", Slot=" + slot
                + ", Attendees=" + attendees + ", Status=" + state.getStatusName();
    }
}