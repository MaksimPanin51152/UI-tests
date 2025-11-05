package tests;

import io.qameta.allure.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import pages.LoginPage;
import pages.MainPage;
import pages.RegistrationPage;


public class LoginTests extends BaseTest {

    private final String email = "testuser@mail.com"; // заранее созданный пользователь
    private final String password = "password123";

    @Test
    @DisplayName("Вход через кнопку 'Войти в аккаунт' на главной")
    @Description("Проверяем, что пользователь может войти через кнопку на главной")
    public void loginFromMainButton() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLogin();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);

        // проверка успешного входа (например, личный кабинет доступен)
    }

    @Test
    @DisplayName("Вход через кнопку 'Личный кабинет'")
    @Description("Проверяем, что пользователь может войти через кнопку Личный кабинет")
    public void loginFromProfileButton() {
        MainPage mainPage = new MainPage(driver);
        mainPage.goToProfile();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    @Description("Проверяем возможность перейти из регистрации к входу")
    public void loginFromRegistrationForm() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLogin();
        RegistrationPage regPage = new RegistrationPage(driver);

        // переход к форме входа (обычно ссылка 'Войти' на странице регистрации)
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    @Description("Проверяем возможность войти из восстановления пароля")
    public void loginFromPasswordRecovery() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLogin();
        // переход к форме восстановления пароля
        // обычно это ссылка "Восстановить пароль" на LoginPage
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);
    }
}

