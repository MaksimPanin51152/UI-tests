package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BasePage {

    private WebDriver driver;
    private WebDriverWait wait;

    private final By emailInput = By.xpath("//fieldset[.//label[text()='Email']]//input");
    private final By passwordInput = By.xpath("//fieldset[.//label[text()='Пароль']]//input");
    private final By loginButton = By.xpath("//button[text()='Войти']");
    private final By forgotPasswordLink = By.xpath("//a[@href='/forgot-password']");

    public LoginPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Step("Логинимся пользователем: {0}")
    public void login(String email, String password) {
        type(emailInput, email);
        type(passwordInput, password);

        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        button.click();
    }

    @Step("Переходим на страницу восстановления пароля")
    public void goToForgotPassword() {
        WebElement forgotLink = wait.until(ExpectedConditions.presenceOfElementLocated(forgotPasswordLink));
        // Скроллим к кнопке, если она не видна
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", forgotLink);
        wait.until(ExpectedConditions.elementToBeClickable(forgotLink)).click();
    }

    // Методы для других тестов
    @Step("Получаем введённый email")
    public String getEmail() {
        return driver.findElement(emailInput).getAttribute("value");
    }

    @Step("Получаем введённый пароль")
    public String getPassword() {
        return driver.findElement(passwordInput).getAttribute("value");
    }
}
