package tests;

import io.qameta.allure.Step;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import pages.ApiHelper;
import pages.DriverHelper;

import java.time.Duration;
import java.util.UUID;

public class BaseTest {

    protected WebDriver driver;
    protected String userEmail;
    protected String userPassword;
    protected String userName;
    protected String accessToken;

    private final String browser = "CHROME"; // или "CHROME"

    @Before
    @Step("Подготовка теста: инициализация браузера и создание уникального пользователя через API")
    public void setUp() {
        driver = DriverHelper.getDriver(browser);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://stellarburgers.education-services.ru/");

        // Генерируем уникальные данные для пользователя
        userEmail = "user" + UUID.randomUUID() + "@mail.com";
        userPassword = "password123";
        userName = "Test User";

        // Создаем пользователя через API и получаем accessToken
        accessToken = ApiHelper.createUser(userEmail, userPassword, userName);
    }

    @After
    @Step("Завершение теста: удаление пользователя и закрытие браузера")
    public void tearDown() {
        // Удаляем пользователя через API
        ApiHelper.deleteUser(accessToken);

        // Закрываем браузер
        DriverHelper.quitDriver();
    }
}
