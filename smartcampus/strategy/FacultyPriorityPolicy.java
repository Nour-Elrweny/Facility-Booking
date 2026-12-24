package smartcampus.strategy;

import smartcampus.decorator.Facility;
import smartcampus.model.TimeSlot;
import smartcampus.model.User;
import smartcampus.model.UserCategory;

public class FacultyPriorityPolicy implements BookingPolicy{

    @Override
    public boolean isAllowed(User user, Facility facility, TimeSlot slot, int attendees){
        if (user == null || facility == null || attendees <= 0 || attendees > facility.getCapacity() || slot.getStartTime() == null || slot.getEndTime() == null){
            return false;
        }
        double maxHours = user.getCategory() == UserCategory.STUDENT ? 3 : 4;
        return slot.getDurationHours() <= maxHours;
    }

    @Override
    public String getPolicyName(){
        return "FacultyPriorityPolicy";
    }
}
