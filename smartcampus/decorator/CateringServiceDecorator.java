package smartcampus.decorator;

public class CateringServiceDecorator extends FacilityDecorator {
    private final double cateringCharge;

    public CateringServiceDecorator(Facility decoratedFacility, double cateringCharge) {
        super(decoratedFacility);
        this.cateringCharge = cateringCharge;
    }

    @Override
    public String getName() {
        return decoratedFacility.getName() + " + Catering Service";
    }

    @Override
    public double getBaseHourlyRate() {
        return decoratedFacility.getBaseHourlyRate() + cateringCharge;
    }
}