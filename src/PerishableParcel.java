public class PerishableParcel extends Parcel {
    
    private final int timeToLive;
    private static final int PERISHABLE_PARCEL_BASE_COST = 3;

    public PerishableParcel(String description, int weight, String deliveryAddress, int sendDay, int timeToLive) {
        super(description, weight, deliveryAddress, sendDay);
        this.timeToLive = timeToLive;

    }


    public boolean isExpired(int currentDay) {
        int sum = sendDay + timeToLive;
        if (sum >= currentDay) {
            return false;
        } else {
            System.out.println("Срок доставки посылки истёк");
            return true;
        }
    }

    @Override
    public void packageItem() {
        super.packageItem();
    }

    @Override
    public Integer calculateDeliveryCost() {
        baseCost = PERISHABLE_PARCEL_BASE_COST;
        return weight * baseCost;
    }


}
