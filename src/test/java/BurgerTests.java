import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;

import static org.junit.Assert.assertEquals;

@RunWith(MockitoJUnitRunner.class)
public class BurgerTests {

    @Mock
    private Bun bun;

    @Mock
    private Ingredient sauce;

    @Mock
    private Ingredient filling;

    private Burger burger;

    private static final int FIRST_INDEX = 0;
    private static final int SECOND_INDEX = 1;

    @Before //Создаю новый экземпляр бургера пред каждым тестом
    public void setUp() {
        burger = new Burger();
    }

    @Test //Тест для setBuns()
    public void setBuns_ShouldAssignBunToBurgerTest() {
        burger.setBuns(bun);
        assertEquals("Поле bun должно быть установлено в переданную булочку", bun, burger.bun);
    }

    //Тесты для addIngredient()
    @Test
    public void addIngredient_ShouldIncreaseIngredientsListSizeByOneTest() {
        burger.addIngredient(sauce);
        assertEquals("Размер списка ингредиентов должен увеличиться на 1", 1, burger.ingredients.size());
    }

    @Test
    public void addIngredient_ShouldAddIngredientToTheEndOfListTest() {
        burger.addIngredient(sauce);
        assertEquals("Добавленный ингредиент должен находиться в начале списка (так как он первый)",
                sauce, burger.ingredients.get(FIRST_INDEX));
    }


    //Тесты для removeIngredient()
    @Test
    public void removeIngredient_ShouldDecreaseListSizeByOneTest() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        int initialSize = burger.ingredients.size();

        burger.removeIngredient(FIRST_INDEX);

        assertEquals("Размер списка должен уменьшиться на 1 после удаления",
                initialSize - 1, burger.ingredients.size());
    }

    @Test
    public void removeIngredient_ShouldRemoveCorrectElementFromListTest() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        burger.removeIngredient(FIRST_INDEX);

        assertEquals("После удаления элемента с индексом 0, на его месте должен быть filling",
                filling, burger.ingredients.get(FIRST_INDEX));
    }
//Тесты для moveIngredient()
@Test
public void moveIngredient_ShouldChangePositionOfIngredientTest() {
    burger.addIngredient(sauce);
    burger.addIngredient(filling);
    burger.moveIngredient(FIRST_INDEX, SECOND_INDEX);

    assertEquals("Ингредиент 'filling' должен оказаться на первой позиции",
            filling, burger.ingredients.get(FIRST_INDEX));
}

    @Test
    public void moveIngredient_ShouldPreserveAllIngredientsTest() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        int initialSize = burger.ingredients.size();

        burger.moveIngredient(FIRST_INDEX, SECOND_INDEX);

        assertEquals("Количество ингредиентов не должно измениться после перемещения",
                initialSize, burger.ingredients.size());
    }
}
