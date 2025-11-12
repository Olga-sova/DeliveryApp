public class StandardParcel extends Parcel {
    private static final int STANDARD_PARCEL_BASE_COST = 2;

    public StandardParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    public Integer calculateDeliveryCost() {
        baseCost = STANDARD_PARCEL_BASE_COST;
        return weight * baseCost;
    }

}
