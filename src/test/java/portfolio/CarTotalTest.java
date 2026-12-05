package portfolio;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CarTotalTest {
    @Test
    public void carTotalTest() {
        int unitPriceInCents = 1250;
        int quantity = 2;

        int subtotalInCents = unitPriceInCents * quantity;
        Assert.assertEquals(2500, subtotalInCents);

    }
}
