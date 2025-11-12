import  java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class DeliveryApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Parcel> allParcels = new ArrayList<>();
    private static final ParcelBox<StandardParcel> standardParcels = new ParcelBox<>();
    private static final ParcelBox<PerishableParcel> perishableParcels = new ParcelBox<>();
    private static final ParcelBox<FragileParcel> fragileParcels = new ParcelBox<>();
    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    printCostOfEveryParcelInBox();
                    System.out.println("Общая стоимость доставок: " + getSumOfDeliveryCost());
                    break;
                case 4:
                    int parcelType = chooseParcelsType();
                    viewTheContent(parcelType);
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 - Посмотреть содержимое коробки");
        System.out.println("0 — Завершить");
    }



    private static void addParcel() {
        int parcelsType = chooseParcelsType();
        List<String> parcelParameters = parametersMenu(parcelsType);
        Parcel parcel = getParcel(parcelParameters, parcelsType);
        allParcels.add(parcel);

        switch (parcelsType) {
            case 1:
                standardParcels.addParcel((StandardParcel) parcel);
                break;
            case 2:
                fragileParcels.addParcel((FragileParcel) parcel);
                break;
            case 3:
                perishableParcels.addParcel((PerishableParcel) parcel);
                break;
        }
    }
    public static int chooseParcelsType(){
        System.out.println("Выберите тип посылки: ");
        System.out.println("1 — стандартная посылка");
        System.out.println("2 — хрупкая посылка");
        System.out.println("3 — срочная посылка");
        int parcelsType = scanner.nextInt();
        scanner.nextLine();
        return parcelsType;
    }

    private static Parcel getParcel(List<String> parcelParameters, int parcelsType) {
        if (parcelsType == 3 && parcelParameters.size() < 5) {
            throw new IllegalArgumentException("Недостаточно параметров для создания срочной посылки.");
        } else if (parcelParameters.size() < 4) {
            throw new IllegalArgumentException("Недостаточно параметров для создания посылки.");
        }

        String description = parcelParameters.get(0);
        int weight = Integer.parseInt(parcelParameters.get(1));
        String address = parcelParameters.get(2);
        int sendDay = Integer.parseInt(parcelParameters.get(3));
        int timeToLive = (parcelsType == 3) ? Integer.parseInt(parcelParameters.get(4)) : 0;

        return switch (parcelsType) {
            case 1 -> new StandardParcel(description, weight, address, sendDay);
            case 2 -> new FragileParcel(description, weight, address, sendDay);
            case 3 -> new PerishableParcel(description, weight, address, sendDay, timeToLive);
            default -> {
                throw new IllegalArgumentException("Ввод неверный.");
            }
        };
    }

    public static List<String> parametersMenu(int parcelsType) {
        List<String> params = new ArrayList<>();
        System.out.println("Введите наименование посылки: ");
        String description = scanner.nextLine();
        params.add(description);

        int weight;
        boolean weightIsValid = false;
        while (!weightIsValid) {
            System.out.println("Введите вес: ");
            weight = scanner.nextInt();
            scanner.nextLine();

            if (weight > Parcel.MAX_WEIGHT) {
                System.out.println("Посылка превышает максимально допустимый вес и не может быть принята.");
            } else {
                params.add(String.valueOf(weight));
                weightIsValid = true;
            }
        }

        System.out.println("Адрес доставки: ");
        String address = scanner.nextLine();
        params.add(address);

        System.out.println("Введите дату доставки: ");
        int sendDay = scanner.nextInt();
        scanner.nextLine();
        params.add(String.valueOf(sendDay));


        if (parcelsType == 3) {
            System.out.println("Введите время жизни посылки (days): ");
            int timeToLive = scanner.nextInt();
            scanner.nextLine();
            params.add(String.valueOf(timeToLive));

        }

        return params;
    }

    public void addParcelToCollection(int parcelsType) {
        addParcel();
    }

    private static void sendParcels() {
        for (Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.deliver();
        }


    }

    public static void viewTheContent(int parcelType) {
        if (parcelType == 1) {
            for (StandardParcel parcel : standardParcels.getAllParcels()) {
                System.out.println(parcel.toString());
            }
        } else if (parcelType == 2) {
            for (FragileParcel parcel : fragileParcels.getAllParcels()) {
                System.out.println(parcel.toString());
            }
        } else if (parcelType == 3) {
            System.out.println("Введите сегодняшнее число:");
            int currentDay = scanner.nextInt();
            for (PerishableParcel parcel : perishableParcels.getAllParcels()) {
                System.out.println(parcel.toString());
                if (parcel.isExpired(currentDay)) {
                    System.out.println("Срок доставки посылки истёк.");
                }
            }
        }
    }

    public static void printCostOfEveryParcelInBox() {
        for(Parcel parcel:allParcels) {
            System.out.println("посылка "+ parcel.description +
                    " стоимостью " + parcel.calculateDeliveryCost());
        }
    }

    public static int getSumOfDeliveryCost() {
        int sumOfDeliveryCost = 0;
        for (Parcel parcel : allParcels) {
            sumOfDeliveryCost += parcel.calculateDeliveryCost();
        }
        return sumOfDeliveryCost;
    }


}



