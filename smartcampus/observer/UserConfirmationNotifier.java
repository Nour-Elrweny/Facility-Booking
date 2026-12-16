package observer;

import model.Booking;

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
        System.out.println("[User Notification] To " + booking.getUser().getName()
                + ": Booking " + booking.getId()
                + " (" + booking.getFacility().getName() + ") is " + eventType);
    }
}