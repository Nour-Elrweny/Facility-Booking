package smartcampus.state;

import smartcampus.model.Booking;

public class PendingState implements BookingState {
    @Override
    public void cancel(Booking booking) {
        booking.getSlot().setBooked(false);
        booking.setState(new CancelledState());
    }

    @Override
    public void complete(Booking booking) {
        throw new IllegalStateException("Cannot complete a pending booking before confirmation.");
    }

    @Override
    public String getStatusName() {
        return "PENDING";
    }
}