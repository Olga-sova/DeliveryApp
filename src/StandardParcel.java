public class StandardParcel extends Parcel {

    public StandardParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    public Integer calculateDeliveryCost() {
        baseCost = 2;
        return weight * baseCost;
    }

}
