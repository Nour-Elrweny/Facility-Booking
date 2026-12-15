package smartcampus.state;

import smartcampus.model.Booking;

public interface BookingState {
    void cancel(Booking booking);
    void complete(Booking booking);
    String getStatusName();
}