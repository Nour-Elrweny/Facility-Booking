package smartcampus.strategy;

import smartcampus.decorator.Facility;
import smartcampus.model.TimeSlot;
import smartcampus.model.User;
import smartcampus.model.UserCategory;

public class StudentDurationLimitPolicy implements BookingPolicy{

    @Override
    public boolean isAllowed(User user, Facility facility, TimeSlot slot, int attendees){
        if (user == null || facility == null || attendees <= 0 || attendees > facility.getCapacity() || slot.getStartTime() == null || slot.getEndTime() == null){
            return false;
        }
        return user.getCategory() != UserCategory.STUDENT || slot.getDurationHours() <= 2;
    }

    @Override
    public String getPolicyName(){
        return "StudentDurationLimitPolicy";
    }
}
