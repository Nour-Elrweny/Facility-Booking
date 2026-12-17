package smartcampus.strategy;

import java.util.List;
import smartcampus.decorator.Facility;
import smartcampus.model.TimeSlot;
import smartcampus.model.User;
import smartcampus.model.UserCategory;

public class StudentDurationLimitPolicy implements BookingPolicy{

    private final List<User> users;
    private final List<Facility> facilities;

    public StudentDurationLimitPolicy(List<User> users, List<Facility> facilities){
        this.users = users;
        this.facilities = facilities;
    }

    @Override
    public boolean isAllowed(String userId, String facilityId, TimeSlot slot, int attendees){
        User user = null;
        for (User U : users) {
            if (U.getUserId().equals(userId)){
                user = U;
            }
        }
        Facility facility = null;
        for (Facility f : facilities){
            if (f.getId().equals(facilityId)){
                facility = f;
            }
        }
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