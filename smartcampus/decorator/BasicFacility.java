package smartcampus.decorator;

import java.util.ArrayList;
import java.util.List;
import smartcampus.model.TimeSlot;

public class BasicFacility implements Facility {
    private final String id;
    private final String name;
    private final String type;
    private final int capacity;
    private final double baseHourlyRate;
    private final List<TimeSlot> freeSlots;

    public BasicFacility(String id, String name, String type, int capacity, double baseHourlyRate) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.capacity = capacity;
        this.baseHourlyRate = baseHourlyRate;
        this.freeSlots = new ArrayList<>();
    }

    public String getType() {
        return type;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getCapacity() {
        return capacity;
    }

    @Override
    public double getBaseHourlyRate() {
        return baseHourlyRate;
    }

    @Override
    public void addTimeSlot(TimeSlot slot) {
        freeSlots.add(slot);
    }

    @Override
    public boolean isSlotFree(TimeSlot slot) {
        if (slot == null || slot.isBooked()) {
            return false;
        }
        for (TimeSlot existing : freeSlots) {
            if (existing.equals(slot)) {
                return !existing.isBooked();
            }
            if (existing.isBooked() && existing.overlapsWith(slot)) {
                return false;
            }
        }
        return false;
    }

    @Override
    public List<TimeSlot> getFreeSlots() {
        List<TimeSlot> available = new ArrayList<>();
        for (TimeSlot slot : freeSlots) {
            if (!slot.isBooked()) {
                available.add(slot);
            }
        }
        return available;
    }

    @Override
    public String toString() {
        return getName() + " [" + type + ", Cap: " + capacity + ", Rate: $" + getBaseHourlyRate() + "/hr]";
    }
}