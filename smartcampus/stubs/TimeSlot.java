package smartcampus.stubs;

// TODO [Member 1]: Replace with Member 1's real TimeSlot class
public class TimeSlot {
    private final String date;
    private final String start;
    private final String end;
    private boolean available = true;

    public TimeSlot(String date, String start, String end) {
        this.date = date;
        this.start = start;
        this.end = end;
    }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return date + " [" + start + "-" + end + "]";
    }
}