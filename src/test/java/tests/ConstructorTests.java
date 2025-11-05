package tests;

import io.qameta.allure.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import pages.ConstructorPage;
import pages.MainPage;

public class ConstructorTests extends BaseTest {

    @Test
    @DisplayName("Переход к разделу 'Булки'")
    @Description("Проверяем, что раздел Булки доступен")
    public void bunsTab() {
        MainPage mainPage = new MainPage(driver);
        mainPage.goToConstructor();
        ConstructorPage constructorPage = new ConstructorPage(driver);
        constructorPage.goToBuns();
    }

    @Test
    @DisplayName("Переход к разделу 'Соусы'")
    @Description("Проверяем, что раздел Соусы доступен")
    public void saucesTab() {
        MainPage mainPage = new MainPage(driver);
        mainPage.goToConstructor();
        ConstructorPage constructorPage = new ConstructorPage(driver);
        constructorPage.goToSauces();
    }

    @Test
    @DisplayName("Переход к разделу 'Начинки'")
    @Description("Проверяем, что раздел Начинки доступен")
    public void fillingsTab() {
        MainPage mainPage = new MainPage(driver);
        mainPage.goToConstructor();
        ConstructorPage constructorPage = new ConstructorPage(driver);
        constructorPage.goToFillings();
    }
}

