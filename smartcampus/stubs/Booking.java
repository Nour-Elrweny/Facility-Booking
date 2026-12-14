package smartcampus.stubs;

// TODO [Member 1]: Replace with Member 1's real Booking class
public class Booking {
    private final String bookingId;
    private final String userId;
    private final String facilityId;
    private final TimeSlot slot;
    private final int attendees;
    private String status = "CONFIRMED";

    public Booking(String bookingId, String userId, String facilityId, TimeSlot slot, int attendees) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.facilityId = facilityId;
        this.slot = slot;
        this.attendees = attendees;
    }

    public String getBookingId() { return bookingId; }
    public String getUserId() { return userId; }
    public String getFacilityId() { return facilityId; }
    public TimeSlot getSlot() { return slot; }
    public int getAttendees() { return attendees; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}