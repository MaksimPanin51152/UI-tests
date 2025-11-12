package tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import pages.ConstructorPage;

import static org.junit.Assert.assertTrue;

@DisplayName("Тесты конструктора бургеров")
public class ConstructorTests extends BaseTest {

    private ConstructorPage constructorPage;

    @Override
    public void setUp() {
        super.setUp();
        constructorPage = new ConstructorPage(driver);
    }

    @Test
    @DisplayName("Проверка вкладки 'Булки'")
    @Description("Проверяем, что после перехода вкладка 'Булки' становится активной")
    public void testBunsTabActive() {
        constructorPage.goToBuns();
        assertTrue("Вкладка 'Булки' должна быть активной", constructorPage.isBunsActive());
    }

    @Test
    @DisplayName("Проверка вкладки 'Соусы'")
    @Description("Проверяем, что после перехода вкладка 'Соусы' становится активной")
    public void testSaucesTabActive() {
        constructorPage.goToSauces();
        assertTrue("Вкладка 'Соусы' должна быть активной", constructorPage.isSaucesActive());
    }

    @Test
    @DisplayName("Проверка вкладки 'Начинки'")
    @Description("Проверяем, что после перехода вкладка 'Начинки' становится активной")
    public void testFillingsTabActive() {
        constructorPage.goToFillings();
        assertTrue("Вкладка 'Начинки' должна быть активной", constructorPage.isFillingsActive());
    }
}
