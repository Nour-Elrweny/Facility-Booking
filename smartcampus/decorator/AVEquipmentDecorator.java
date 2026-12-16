package smartcampus.decorator;

public class AVEquipmentDecorator extends FacilityDecorator {
    private final double equipmentCharge;

    public AVEquipmentDecorator(Facility decoratedFacility, double equipmentCharge) {
        super(decoratedFacility);
        this.equipmentCharge = equipmentCharge;
    }

    @Override
    public String getName() {
        return decoratedFacility.getName() + " + AV Equipment";
    }

    @Override
    public double getBaseHourlyRate() {
        return decoratedFacility.getBaseHourlyRate() + equipmentCharge;
    }
}