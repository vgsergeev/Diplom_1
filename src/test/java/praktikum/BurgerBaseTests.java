package praktikum;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class BurgerBaseTests {

    private Burger burger;

    @Mock
    private Bun bunMock;

    @Mock
    private Ingredient firstIngredientMock;

    @Mock
    private Ingredient secondIngredientMock;

    @Before
    public void setUpTest() {
        burger = new Burger();
    }

    @Test
    public void testSetBuns() {
        Mockito.when(bunMock.getName()).thenReturn("Test Bun");
        burger.setBuns(bunMock);
        Assert.assertEquals("Bun NOT Set","Test Bun", burger.bun.getName());
    }

    @Test
    public void testAddIngredient() {
        Mockito.when(firstIngredientMock.getName()).thenReturn("Test Ingredient");
        burger.addIngredient(firstIngredientMock);
        Assert.assertEquals("Incorrect ingredient added", "Test Ingredient", burger.ingredients.get(0).getName());
    }

    @Test
    public void testRemoveIngredient() {
        burger.addIngredient(firstIngredientMock);
        burger.removeIngredient(0);
        Assert.assertTrue("Ingredient NOT Removed", burger.ingredients.isEmpty());
    }

    @Test
    public void testMoveIngredient() {
        burger.addIngredient(firstIngredientMock);
        burger.addIngredient(secondIngredientMock);
        burger.moveIngredient(0,1);
        Assert.assertEquals("First ingredient NOT moved down", firstIngredientMock, burger.ingredients.get(1));
    }
}