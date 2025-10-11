package praktikum;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mockito;
import java.util.HashMap;
import java.util.Map;
import static org.mockito.Mockito.mock;

@RunWith(Parameterized.class)
public class BurgerReceiptWithParametersTest {

    private final String bunName;
    private final HashMap<String, IngredientType> ingredients;

    public BurgerReceiptWithParametersTest(String bunName, HashMap<String, IngredientType> ingredients) {
        this.bunName = bunName;
        this.ingredients = ingredients;
    }

    @Parameterized.Parameters(name = "{0} is used for burger base")
    public static Object[][] getTestData(){
        return new Object[][] {
                {"Bread", new HashMap<>()},
                {"Charcoal Bun", new HashMap<>(Map.of
                        ("Mustard",IngredientType.SAUCE))},
                {"White Bun", new HashMap<>(Map.of
                        ("Ketchup",IngredientType.SAUCE,
                                "Beef Cutlet",IngredientType.FILLING))},
                {"Muffin", new HashMap<>(Map.of
                        ("Hollandaise Sauce",IngredientType.SAUCE,
                                "Pork Cutlet",IngredientType.FILLING,
                                        "Egg",IngredientType.FILLING))},
        };
    }

    @Test
    public void testCorrectReceiptCheck() {

        Burger burger = new Burger();
        Bun bunMock = mock(Bun.class);
        Mockito.when(bunMock.getName()).thenReturn(bunName);
        Mockito.when(bunMock.getPrice()).thenReturn(0f);
        burger.setBuns(bunMock);
        StringBuilder expectedReceipt = new StringBuilder(String.format("(==== %s ====)%n", bunName));

        for (HashMap.Entry<String, IngredientType> ingredient : ingredients.entrySet()) {
            Ingredient ingredientMock = mock(Ingredient.class);
            Mockito.when(ingredientMock.getType()).thenReturn(ingredient.getValue());
            Mockito.when(ingredientMock.getName()).thenReturn(ingredient.getKey());
            Mockito.when(ingredientMock.getPrice()).thenReturn(0f);
            burger.addIngredient(ingredientMock);
            expectedReceipt.append(String.format("= %s %s =%n", ingredient.getValue().toString().toLowerCase(),
                    ingredient.getKey()));
        }

        expectedReceipt.append(String.format("(==== %s ====)%n", bunName));
        expectedReceipt.append(String.format("%nPrice: %f%n", 0f));

        Assert.assertEquals("Incorrect receipt", expectedReceipt.toString(), burger.getReceipt());
    }
}