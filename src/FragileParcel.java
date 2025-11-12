public class FragileParcel extends Parcel  implements Trackable {
    private static final int FRAGILE_PARCEL_BASE_COST = 4;

    public FragileParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    public Integer calculateDeliveryCost() {
        baseCost = FRAGILE_PARCEL_BASE_COST;
        return weight * baseCost;
    }

    @Override
    public void packageItem() {
        System.out.println("Посылка " + getDescription() + " упакована в защитную плёнку.");
    }

}
