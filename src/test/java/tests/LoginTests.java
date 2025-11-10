package tests;

import io.qameta.allure.Description;
import org.junit.Test;
import pages.ForgotPasswordPage;
import pages.LoginPage;
import pages.MainPage;
import pages.RegistrationPage;

public class LoginTests extends BaseTest {

    private final String email = "testuser@mail.com";
    private final String password = "password123";

    @Test
    @Description("Проверяем различные варианты входа в аккаунт")
    public void testLogin() {
        MainPage mainPage = new MainPage(driver);

        // 1) Вход через кнопку "Войти в аккаунт" на главной
        mainPage.clickLogin();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);

        // Вернуться на главную для следующего сценария
        driver.navigate().to("https://stellarburgers.education-services.ru/");

        // 2) Вход через кнопку "Личный кабинет"
        mainPage.goToProfile();
        loginPage.login(email, password);

        // Вернуться на главную для следующего сценария
        driver.navigate().to("https://stellarburgers.education-services.ru/");

        // 3) Вход через кнопку в форме регистрации
        mainPage.clickLogin();
        RegistrationPage regPage = new RegistrationPage(driver);
        regPage.goToLogin(); // переходим на форму входа из регистрации
        loginPage.login(email, password);

        // Вернуться на главную для следующего сценария
        driver.navigate().to("https://stellarburgers.education-services.ru/");

        // 4) Вход через кнопку в форме восстановления пароля
        mainPage.clickLogin();
        ForgotPasswordPage forgotPage = new ForgotPasswordPage(driver);
        forgotPage.goToLogin(); // переходим на форму входа из восстановления пароля
        loginPage.login(email, password);
    }
}

