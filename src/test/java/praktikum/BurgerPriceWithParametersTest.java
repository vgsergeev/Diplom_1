package praktikum;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mockito;
import static org.mockito.Mockito.mock;

@RunWith(Parameterized.class)
public class BurgerPriceWithParametersTest {

    private final float bunPrice;
    private final float[] ingredientsPrices;
    private final float expectedTotalPrice;

    public BurgerPriceWithParametersTest(float bunPrice, float[] ingredientsPrices, float expectedTotalPrice) {
        this.bunPrice = bunPrice;
        this.ingredientsPrices = ingredientsPrices;
        this.expectedTotalPrice = expectedTotalPrice;
    }

    @Parameterized.Parameters(name = "In test {index} the total price of a burger should be equal to {2}")
    public static Object[][] getTestData(){
        return new Object[][] {
                {988f, new float[]{}, 1976f},
                {1255f, new float[]{90f}, 2600f},
                {988f, new float[]{88f, 1377f}, 3441f},
                {1255f, new float[]{80f, 424f, 874f}, 3888f},
        };
    }

    @Test
    public void testCorrectTotalPriceCheck () {

        Burger burger = new Burger();
        Bun bunMock = mock(Bun.class);
        Mockito.when(bunMock.getPrice()).thenReturn(bunPrice);
        burger.setBuns(bunMock);

        for (float ingredientPrice : ingredientsPrices) {
            Ingredient ingredientMock = mock(Ingredient.class);
            Mockito.when(ingredientMock.getPrice()).thenReturn(ingredientPrice);
            burger.addIngredient(ingredientMock);
        }

        Assert.assertEquals("The total price of a burger was calculated incorrectly",
                expectedTotalPrice, burger.getPrice(), 0);
    }
}