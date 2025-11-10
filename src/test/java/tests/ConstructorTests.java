package tests;

import io.qameta.allure.Description;
import org.junit.Test;
import pages.ConstructorPage;
import pages.MainPage;

import static org.junit.Assert.assertTrue;

public class ConstructorTests extends BaseTest {

    @Test
    @Description("Проверяем разделы конструктора в выбранном браузере")
    public void testConstructorTabs() {
        MainPage mainPage = new MainPage(driver);
        mainPage.goToConstructor();

        ConstructorPage constructorPage = new ConstructorPage(driver);

        constructorPage.goToBuns();
        assertTrue("Вкладка 'Булки' должна быть активной", constructorPage.isBunsActive());

        constructorPage.goToSauces();
        assertTrue("Вкладка 'Соусы' должна быть активной", constructorPage.isSaucesActive());

        constructorPage.goToFillings();
        assertTrue("Вкладка 'Начинки' должна быть активной", constructorPage.isFillingsActive());
    }
}
