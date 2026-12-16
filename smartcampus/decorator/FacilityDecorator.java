package smartcampus.decorator;

import java.util.List;
import smartcampus.model.TimeSlot;

public abstract class FacilityDecorator implements Facility {
    protected final Facility decoratedFacility;

    public FacilityDecorator(Facility decoratedFacility) {
        this.decoratedFacility = decoratedFacility;
    }

    @Override
    public String getId() {
        return decoratedFacility.getId();
    }

    @Override
    public String getName() {
        return decoratedFacility.getName();
    }

    @Override
    public int getCapacity() {
        return decoratedFacility.getCapacity();
    }

    @Override
    public double getBaseHourlyRate() {
        return decoratedFacility.getBaseHourlyRate();
    }

    @Override
    public boolean isSlotFree(TimeSlot slot) {
        return decoratedFacility.isSlotFree(slot);
    }

    @Override
    public List<TimeSlot> getFreeSlots() {
        return decoratedFacility.getFreeSlots();
    }

    @Override
    public void addTimeSlot(TimeSlot slot) {
        decoratedFacility.addTimeSlot(slot);
    }

    @Override
    public String toString() {
        return getName() + " [Cap: " + getCapacity() + ", Rate: $" + getBaseHourlyRate() + "/hr]";
    }
}