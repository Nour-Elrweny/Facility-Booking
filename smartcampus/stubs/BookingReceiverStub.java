package smartcampus.stubs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// TODO [Member 1 & Member 5]: Replace stub receiver logic with Member 1's repository/State
// and Member 5's Facade/Observer wiring once ready.
public class BookingReceiverStub {
    private final Map<String, Booking> bookings = new HashMap<>();
    private int counter = 1;

    public Booking createBooking(String userId, String facilityId, TimeSlot slot, int attendees, BookingPolicy policy) {
        if (slot == null || !slot.isAvailable()) {
            throw new IllegalStateException("Time slot is unavailable or already booked.");
        }
        if (attendees <= 0) {
            throw new IllegalArgumentException("Attendee count must be positive.");
        }
        // TODO [Member 2]: Delegate rule/capacity/policy validation to Member 2's policy/validator
        if (policy != null && !policy.isAllowed(userId, facilityId, slot, attendees)) {
            throw new IllegalStateException("Rejected by policy: " + policy.getPolicyName());
        }

        // TODO [Member 1]: Replace slot flag & status handling with Member 1's Facility/State pattern
        slot.setAvailable(false);
        String id = "BK-" + (counter++);
        Booking booking = new Booking(id, userId, facilityId, slot, attendees);
        bookings.put(id, booking);

        // TODO [Member 5]: Trigger Observer notification for booking creation
        System.out.println("   -> [Stub Receiver] Created " + id + " for " + userId + " on " + facilityId);
        return booking;
    }

    public boolean cancelBooking(String bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking == null) {
            throw new IllegalArgumentException("Booking not found: " + bookingId);
        }
        // TODO [Member 1]: Let BookingState handle valid vs. invalid state transitions
        if (!"CONFIRMED".equals(booking.getStatus())) {
            throw new IllegalStateException("Cannot cancel booking in state: " + booking.getStatus());
        }

        booking.setStatus("CANCELLED");
        booking.getSlot().setAvailable(true);

        // TODO [Member 5]: Trigger Observer notification for booking cancellation
        System.out.println("   -> [Stub Receiver] Cancelled " + bookingId + "; slot restored.");
        return true;
    }

    public boolean completeBooking(String bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking == null) {
            throw new IllegalArgumentException("Booking not found: " + bookingId);
        }
        // TODO [Member 1]: Let BookingState handle valid vs. invalid state transitions
        if (!"CONFIRMED".equals(booking.getStatus())) {
            throw new IllegalStateException("Cannot complete booking in state: " + booking.getStatus());
        }

        booking.setStatus("COMPLETED");

        // TODO [Member 5]: Trigger Observer notification for booking completion
        System.out.println("   -> [Stub Receiver] Completed " + bookingId);
        return true;
    }

    public boolean reconfirmBooking(String bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking == null || !"CANCELLED".equals(booking.getStatus()) || !booking.getSlot().isAvailable()) {
            throw new IllegalStateException("Cannot reconfirm booking: " + bookingId);
        }
        booking.getSlot().setAvailable(false);
        booking.setStatus("CONFIRMED");
        System.out.println("   -> [Stub Receiver] Reconfirmed " + bookingId);
        return true;
    }

    public List<Booking> listBookingsByUser(String userId) {
        List<Booking> result = new ArrayList<>();
        for (Booking b : bookings.values()) {
            if (b.getUserId().equals(userId)) {
                result.add(b);
            }
        }
        return result;
    }
}