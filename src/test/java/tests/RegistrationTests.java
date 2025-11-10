package tests;

import io.qameta.allure.Description;
import org.junit.Assert;
import org.junit.Test;
import pages.LoginPage;
import pages.MainPage;
import pages.RegistrationPage;

import java.util.UUID;

public class RegistrationTests extends BaseTest {

    @Test
    @Description("Проверяем регистрацию нового пользователя и ошибки при коротком пароле")
    public void testRegistration() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLogin();

        RegistrationPage regPage = new RegistrationPage(driver);

        // Генерируем случайные данные
        String randomEmail = "user" + UUID.randomUUID() + "@mail.com";
        String password = "password123";
        String name = "Test User";

        // Успешная регистрация
        regPage.register(name, randomEmail, password);

        // После регистрации открывается страница логина
        LoginPage loginPage = new LoginPage(driver);

        // Проверяем, что поля email и пароль предзаполнены
        Assert.assertEquals("Email не совпадает!", randomEmail, loginPage.getEmail());
        Assert.assertEquals("Пароль не совпадает!", password, loginPage.getPassword());

        // Проверка регистрации с коротким паролем
        mainPage.clickLogin();
        RegistrationPage regPage2 = new RegistrationPage(driver);
        String randomEmailShort = "user" + UUID.randomUUID() + "@mail.com";
        regPage2.register(name, randomEmailShort, "123");

        Assert.assertTrue("Ошибка пароля не отображается!", regPage2.isPasswordErrorDisplayed());
    }
}
