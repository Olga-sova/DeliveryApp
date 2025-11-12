import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class PerishableParcelTest {

    @Test
    void testIsExpiredWhenExpired() {
        PerishableParcel parcel = new PerishableParcel("Описание", 10, "Адрес", 1, 5);
        boolean isExpired = parcel.isExpired(10);
        assertTrue(isExpired);
    }

    @Test
    void testIsExpiredWhenNotExpired() {
        PerishableParcel parcel = new PerishableParcel("Описание", 10, "Адрес", 1, 10);
        boolean isExpired = parcel.isExpired(5);
        assertFalse(isExpired);
    }
}