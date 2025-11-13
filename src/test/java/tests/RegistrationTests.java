package tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Assert;
import org.junit.Test;
import pages.LoginPage;
import pages.MainPage;
import pages.RegistrationPage;

import java.util.UUID;

@DisplayName("Тесты регистрации пользователя")
public class RegistrationTests extends BaseTest {

    @Test
    @DisplayName("Успешная регистрация нового пользователя")
    @Description("Проверяем успешную регистрацию уникального пользователя и предзаполнение полей логина")
    public void testSuccessfulRegistration() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLogin();

        RegistrationPage regPage = new RegistrationPage(driver);

        // Генерируем уникальные данные
        String randomEmail = "user" + UUID.randomUUID() + "@mail.com";
        String password = "password123";
        String name = "Test User";

        // Регистрация
        regPage.register(name, randomEmail, password);

        // Переходим на страницу логина (после успешной регистрации)
        LoginPage loginPage = new LoginPage(driver);

        // Проверяем предзаполнение
        Assert.assertEquals("Email не совпадает!", randomEmail, loginPage.getEmail());
        Assert.assertEquals("Пароль не совпадает!", password, loginPage.getPassword());
    }

    @Test
    @DisplayName("Регистрация с коротким паролем")
    @Description("Проверяем, что при попытке регистрации с паролем < 6 символов отображается ошибка")
    public void testRegistrationWithShortPassword() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLogin();

        RegistrationPage regPage = new RegistrationPage(driver);

        // Уникальные данные
        String randomEmail = "user" + UUID.randomUUID() + "@mail.com";
        String password = "123"; // короткий пароль
        String name = "Test User";

        // Попытка регистрации
        regPage.register(name, randomEmail, password);

        // Проверяем отображение ошибки
        Assert.assertTrue("Ошибка пароля не отображается!", regPage.isPasswordErrorDisplayed());
    }
}
