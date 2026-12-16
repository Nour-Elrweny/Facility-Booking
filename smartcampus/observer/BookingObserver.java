package observer;

import model.Booking;
/**
 *
 * @author El-Noby
 */
public interface BookingObserver {
    public void onBookingEvent(BookingEventType eventType, Booking booking);
}
