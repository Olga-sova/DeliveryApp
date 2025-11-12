import java.util.ArrayList;
import java.util.List;

public class ParcelBox<T extends Parcel> {
    private final List<T> parcels = new ArrayList<>();

    // Метод для добавления посылки в коробку
    public void addParcel(T parcel) {
        parcels.add(parcel);
        System.out.println("посылка подготовлена к погрузке");
    }

    // Метод для получения всех посылок от разных пользователей из коробки
    public List<T> getAllParcels() {
        return parcels;
    }



}
