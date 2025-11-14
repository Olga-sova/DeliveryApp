public class FragileParcel extends Parcel  implements Trackable {

    public FragileParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    public Integer calculateDeliveryCost() {
        baseCost = 4;
        return weight * baseCost;
    }

    @Override
    public void packageItem() {
        System.out.println("Посылка" + getDescription() + " обёрнута в защитную плёнку.");
        System.out.println("Посылка " + getDescription() + " упакована.");

    }

}
