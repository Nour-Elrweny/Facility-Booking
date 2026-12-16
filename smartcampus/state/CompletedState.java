package smartcampus.state;

import smartcampus.model.Booking;

public class CompletedState implements BookingState {
    @Override
    public void cancel(Booking booking) {
        throw new IllegalStateException("Cannot cancel a booking that is already completed.");
    }

    @Override
    public void complete(Booking booking) {
        throw new IllegalStateException("Booking is already completed.");
    }

    @Override
    public String getStatusName() {
        return "COMPLETED";
    }
}