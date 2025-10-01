package Task4;

import org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class PriceCalculatorTest {

    private final PriceCalculator priceCalculator = new PriceCalculator();

    @Test
    public void shouldBeNegativeWhenBikeAndDistanceIs0Km() {
      Integer price = priceCalculator.calculatePrice(TransportType.BIKE,0);
      assertEquals(price,-1);
    }

    @Test
    public void shouldReturn100ForBikeAndDistanceIs10Km() {
        Integer price = priceCalculator.calculatePrice(TransportType.BIKE,10);
        assertEquals(price,10 * 10);
    }

    @Test
    public void shouldBeNegativeWhenBikeAndDistanceIs21Km() {
        Integer price = priceCalculator.calculatePrice(TransportType.BIKE,21);
        assertEquals(price,-2);
    }


    @Test
    public void shouldBeNegativeWhenCarAndDistanceIs0Km() {
        Integer price = priceCalculator.calculatePrice(TransportType.CAR,0);
        assertEquals(price,-1);
    }

    @Test
    public void shouldBeNegativeWhenCarAndDistanceIs1001Km() {
        Integer price = priceCalculator.calculatePrice(TransportType.CAR,1001);
        assertEquals(price,-2);
    }

    @Test
    public void shouldReturn100ForCarAndDistanceIs1000Km() {
        Integer price = priceCalculator.calculatePrice(TransportType.CAR,1000);
        assertEquals(price,1000*7);
    }


    @Test
    public void shouldBeNegativeWhenTruckAndDistanceIs0Km() {
        Integer price = priceCalculator.calculatePrice(TransportType.TRUCK,0);
        assertEquals(price,-1);
    }

    @Test
    public void shouldReturn5000ForTruckAndDistanceIs1000Km() {
        Integer price = priceCalculator.calculatePrice(TransportType.TRUCK,1000);
        assertEquals(price,1000*5);
    }

    @Test
    public void shouldBeNullWhenDroneAndDistanceIs0Km() {

        assertNull(priceCalculator.calculatePrice(TransportType.DRONE,0));
    }
}
