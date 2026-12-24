package smartcampus.strategy;

import smartcampus.decorator.Facility;
import smartcampus.model.TimeSlot;
import smartcampus.model.User;

public interface BookingPolicy{
    boolean isAllowed(User user, Facility facility, TimeSlot slot, int attendees);
    String getPolicyName();
}


