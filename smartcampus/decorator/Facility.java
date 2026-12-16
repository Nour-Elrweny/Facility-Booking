package smartcampus.decorator;

import java.util.List;
import smartcampus.model.TimeSlot;

public interface Facility {
    String getId();
    String getName();
    int getCapacity();
    double getBaseHourlyRate();
    boolean isSlotFree(TimeSlot slot);
    List<TimeSlot> getFreeSlots();
    void addTimeSlot(TimeSlot slot);
}