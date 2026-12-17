package smartcampus.observer;

import smartcampus.model.Booking;

/**
 *
 * @author El-Noby
 */

public class UserConfirmationNotifier implements BookingObserver {
    private final BookingSubject subject;

    public UserConfirmationNotifier(BookingSubject subject) {
        this.subject = subject;
        subscribe();
    }

    public void subscribe() {
        subject.registerObserver(this);
    }

    public void unsubscribe() {
        subject.removeObserver(this);
    }

    @Override
    public void onBookingEvent(BookingEventType eventType, Booking booking) {
        if (booking == null) return;
        String userName = (booking.getUser() != null)
                ? booking.getUser().getName()
                : booking.getUserId();
        String facilityName = (booking.getFacility() != null)
                ? booking.getFacility().getName()
                : booking.getFacilityId();
        System.out.println("[User Notification] To " + userName
                + ": Booking " + booking.getBookingId()
                + " (" + facilityName + ") is " + eventType);
    }
}