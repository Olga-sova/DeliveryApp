import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class DeliveryAppTest {

    private DeliveryApp deliveryApp;

    @BeforeEach
    public void setUp() {
        deliveryApp = new DeliveryApp();
    }

    @Test
    public void testWeightValidation() {

        List<String> params = DeliveryApp.parametersMenu(1);
        assertTrue(params.isEmpty(), "Список параметров должен быть пустым при превышении допустимого веса.");

        params = DeliveryApp.parametersMenu(1);
        assertFalse(params.isEmpty(), "Список параметров не должен быть пустым для допустимого веса.");
    }

    @Test
    public void testCalculateCostsStandardScenario() {
        deliveryApp.addParcelToCollection(1);
        deliveryApp.addParcelToCollection(2);

        int expectedTotalCost = 30;
        assertEquals(expectedTotalCost,
                DeliveryApp.getSumOfDeliveryCost());
    }

    @Test
    public void testCalculateCostsEmptyParcels() {

        int expectedTotalCost = 0;
        assertEquals(expectedTotalCost, DeliveryApp.getSumOfDeliveryCost());
    }
}