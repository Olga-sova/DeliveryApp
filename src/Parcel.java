abstract class Parcel {
    protected String description; // описание, строка
    protected int weight; // вес
    protected String deliveryAddress; // адрес доставки
    protected int sendDay;
    protected int baseCost;
    protected static final int MAX_WEIGHT = 20;

    public Parcel(String description, int weight, String deliveryAddress, int sendDay) {
        this.description = description;
        this.weight = weight;
        this.deliveryAddress = deliveryAddress;
        this.sendDay = sendDay;

    }



    public void packageItem(){
        System.out.println("Посылка " + description + " упакована.");
    }

    void deliver() {
        System.out.println(toString());
    }

    public Integer calculateDeliveryCost() {
       return weight * baseCost;
    }

    public String getDescription() {
        return description;
    }



    @Override
    public String toString() {
        return "Посылка " +
                description +
                ", весом " + weight +
                ", адрес доставки: " + deliveryAddress +
                ", день доставки: " + sendDay;
    }

}

