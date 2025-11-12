public interface Trackable {

    public default void  reportStatus(String description, String newLocation) {
        System.out.println("Хрупкая посылка " + description + " изменила своё местоположение на " +
                newLocation);
    }
}
