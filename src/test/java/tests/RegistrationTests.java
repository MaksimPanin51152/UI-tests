package tests;

import io.qameta.allure.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.MainPage;
import pages.RegistrationPage;

import java.util.UUID;

public class RegistrationTests extends BaseTest {

    @Test
    @DisplayName("Успешная регистрация нового пользователя")
    @Description("Проверяем, что пользователь может зарегистрироваться с корректными данными")
    public void successfulRegistration() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLogin(); // переходим к форме входа
        RegistrationPage regPage = new RegistrationPage(driver);

        String randomEmail = "user" + UUID.randomUUID() + "@mail.com";
        regPage.register("Test User", randomEmail, "password123");

        // Проверка: после регистрации можно попасть в личный кабинет
        // Например, проверка наличия кнопки 'Выйти' на ProfilePage
    }

    @Test
    @DisplayName("Ошибка при некорректном пароле")
    @Description("Минимальная длина пароля — 6 символов")
    public void shortPasswordError() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLogin();
        RegistrationPage regPage = new RegistrationPage(driver);

        String randomEmail = "user" + UUID.randomUUID() + "@mail.com";
        regPage.register("Test User", randomEmail, "123"); // короткий пароль

        assert regPage.isPasswordErrorDisplayed() : "Ошибка пароля не отображается!";
    }
}
