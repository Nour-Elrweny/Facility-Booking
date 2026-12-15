package smartcampus.state;

import smartcampus.model.Booking;

public class CancelledState implements BookingState {
    @Override
    public void cancel(Booking booking) {
        throw new IllegalStateException("Booking is already cancelled.");
    }

    @Override
    public void complete(Booking booking) {
        throw new IllegalStateException("Cannot complete a cancelled booking.");
    }

    @Override
    public String getStatusName() {
        return "CANCELLED";
    }
}