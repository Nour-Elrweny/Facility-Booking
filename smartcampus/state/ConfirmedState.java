package smartcampus.state;

import smartcampus.model.Booking;

public class ConfirmedState implements BookingState {
    @Override
    public void cancel(Booking booking) {
        booking.getSlot().setBooked(false);
        booking.setState(new CancelledState());
    }

    @Override
    public void complete(Booking booking) {
        booking.getSlot().setBooked(false);
        booking.setState(new CompletedState());
    }

    @Override
    public String getStatusName() {
        return "CONFIRMED";
    }
}