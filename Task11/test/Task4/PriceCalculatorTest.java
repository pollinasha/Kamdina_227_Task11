package Task4;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class PriceCalculatorTest {

    private final PriceCalculator priceCalculator = new PriceCalculator();

    @Test
    public void shouldBeNegativeWhenBikeAndDistanceIs0Km() {
        // ваш код
        assertEquals(-1, priceCalculator.calculatePrice(TransportType.BIKE, 0));
    }

    @Test
    public void shouldReturn100ForBikeAndDistanceIs10Km() {
        // ваш код
        assertEquals(10 * 10, priceCalculator.calculatePrice(TransportType.BIKE, 10));
    }

    @Test
    public void shouldBeNegativeWhenBikeAndDistanceIs21Km() {
        // ваш код
        assertEquals(-2, priceCalculator.calculatePrice(TransportType.BIKE, 21));
    }


    @Test
    public void shouldBeNegativeWhenCarAndDistanceIs0Km() {
        // ваш код
        assertEquals(-1, priceCalculator.calculatePrice(TransportType.CAR, 0));
    }

    @Test
    public void shouldBeNegativeWhenCarAndDistanceIs1001Km() {
        // ваш код
        assertEquals(-2, priceCalculator.calculatePrice(TransportType.CAR, 1001));
    }

    @Test
    public void shouldReturn100ForCarAndDistanceIs1000Km() {
        // ваш код
        assertEquals(1000 * 7, priceCalculator.calculatePrice(TransportType.CAR, 1000));
    }


    @Test
    public void shouldBeNegativeWhenTruckAndDistanceIs0Km() {
        // ваш код
        assertEquals(-1, priceCalculator.calculatePrice(TransportType.TRUCK, 0));
    }

    @Test
    public void shouldReturn5000ForTruckAndDistanceIs1000Km() {
        // ваш код
        assertEquals(1000 * 5, priceCalculator.calculatePrice(TransportType.TRUCK, 1000));
    }

    @Test
    public void shouldBeNullWhenDroneAndDistanceIs0Km() {
        // ваш код
        assertNull(priceCalculator.calculatePrice(TransportType.DRONE, 0));
    }
}

