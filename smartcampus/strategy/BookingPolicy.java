package smartcampus.strategy;

import smartcampus.model.TimeSlot;

public interface BookingPolicy{
    boolean isAllowed(String userId, String facilityId, TimeSlot slot, int attendees);
    String getPolicyName();
}