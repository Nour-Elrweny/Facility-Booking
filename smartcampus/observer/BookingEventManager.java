
package smartcampus.observer;

import java.util.ArrayList;
import java.util.List;
import smartcampus.model.Booking;
/**
 *
 * @author El-Noby
 */


public class BookingEventManager implements BookingSubject {
    private final List<BookingObserver> observers = new ArrayList<>();
    private BookingEventType latestEventType;
    private Booking latestBooking;

    @Override
    public void registerObserver(BookingObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void removeObserver(BookingObserver observer) {
        observers.remove(observer);
    }

    public void subscribe(BookingObserver observer) {
        registerObserver(observer);
    }

    public void unsubscribe(BookingObserver observer) {
        removeObserver(observer);
    }

    @Override
    public void notifyObservers() {
        for (BookingObserver observer : observers) {
            observer.onBookingEvent(latestEventType, latestBooking);
        }
    }

    public void notifyObservers(BookingEventType eventType, Booking booking) {
        this.latestEventType = eventType;
        this.latestBooking = booking;
        notifyObservers();
    }
}