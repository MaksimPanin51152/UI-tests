package tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import pages.ForgotPasswordPage;
import pages.LoginPage;
import pages.MainPage;
import pages.ProfilePage;
import pages.RegistrationPage;

import static org.junit.Assert.assertTrue;

@DisplayName("Тесты авторизации пользователя")
public class LoginTests extends BaseTest {

    @Test
    @DisplayName("Авторизация через кнопку 'Войти в аккаунт' на главной странице")
    @Description("Проверяем, что пользователь может войти через кнопку 'Войти в аккаунт' на главной странице")
    public void loginViaMainPageButton() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLogin();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(userEmail, userPassword);

        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.goToProfile();

        assertTrue("Кнопка 'Выйти' должна отображаться после входа", profilePage.isLogoutButtonDisplayed());
    }

    @Test
    @DisplayName("Авторизация через кнопку 'Личный кабинет'")
    @Description("Проверяем, что пользователь может войти через кнопку 'Личный кабинет'")
    public void loginViaPersonalAccountButton() {
        MainPage mainPage = new MainPage(driver);
        mainPage.goToProfile();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(userEmail, userPassword);

        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.goToProfile();
        assertTrue("Кнопка 'Выйти' должна отображаться после входа", profilePage.isLogoutButtonDisplayed());
    }

    @Test
    @DisplayName("Авторизация через форму регистрации")
    @Description("Проверяем, что пользователь может войти через форму регистрации")
    public void loginViaRegistrationForm() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLogin(); // открываем страницу входа

        // Переходим на страницу регистрации
        RegistrationPage regPage = new RegistrationPage(driver);
        regPage.goToRegistrationPage(); // кликаем "Зарегистрироваться"

        // На странице регистрации возвращаемся на логин
        regPage.goToLogin();

        // Логинимся
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(userEmail, userPassword);

        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.goToProfile();
        assertTrue("Кнопка 'Выйти' должна отображаться после входа", profilePage.isLogoutButtonDisplayed());
    }

    @Test
    @DisplayName("Авторизация через форму восстановления пароля")
    @Description("Проверяем, что пользователь может войти через форму восстановления пароля")
    public void loginViaPasswordRecoveryForm() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLogin();

        ForgotPasswordPage forgotPage = new ForgotPasswordPage(driver);
        forgotPage.goToLogin();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(userEmail, userPassword);

        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.goToProfile();
        assertTrue("Кнопка 'Выйти' должна отображаться после входа", profilePage.isLogoutButtonDisplayed());
    }
}
