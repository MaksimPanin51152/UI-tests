package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegistrationPage extends BasePage {

    private WebDriver driver;
    private WebDriverWait wait;

    private final By nameInput = By.xpath("//fieldset[.//label[text()='Имя']]//input");
    private final By emailInput = By.xpath("//fieldset[.//label[text()='Email']]//input");
    private final By passwordInput = By.xpath("//fieldset[.//label[text()='Пароль']]//input");
    private final By registerButton = By.xpath("//button[text()='Зарегистрироваться']");
    private final By loginLink = By.xpath("//p[contains(text(),'Уже зарегистрированы?')]//a[text()='Войти']");
    private final By passwordError = By.xpath("//p[contains(text(),'Некорректный пароль')]");
    private final By goToRegisterLink = By.xpath("//a[@href='/register']");

    public RegistrationPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Step("Переходим на страницу регистрации")
    public void goToRegistrationPage() {
        WebElement registerLink = wait.until(ExpectedConditions.elementToBeClickable(goToRegisterLink));
        registerLink.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput));
    }

    @Step("Регистрируем пользователя: {0}, {1}")
    public void register(String name, String email, String password) {
        // Если нужно, перейти на страницу регистрации
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput));

        type(nameInput, name);
        type(emailInput, email);
        type(passwordInput, password);

        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(registerButton));
        submitButton.click();
    }

    @Step("Проверяем отображение ошибки некорректного пароля")
    public boolean isPasswordErrorDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(passwordError)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Переходим на страницу входа из формы регистрации")
    public void goToLogin() {
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(loginLink));
        link.click();
    }
}
