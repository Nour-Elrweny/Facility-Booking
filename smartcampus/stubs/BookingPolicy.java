package smartcampus.stubs;

// TODO [Member 2]: Replace with Member 2's real BookingPolicy interface/class
public interface BookingPolicy {
    boolean isAllowed(String userId, String facilityId, TimeSlot slot, int attendees);
    String getPolicyName();
}