package smartcampus.observer;

/**
 *
 * @author El-Noby
 */
public interface BookingSubject {
    void registerObserver(BookingObserver observer);
    void removeObserver(BookingObserver observer);
    void notifyObservers();
}
