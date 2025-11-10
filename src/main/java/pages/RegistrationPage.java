package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage extends BasePage {

    private final By nameInput = By.xpath("//fieldset[.//label[text()='Имя']]//input");
    private final By emailInput = By.xpath("//fieldset[.//label[text()='Email']]//input");
    private final By passwordInput = By.xpath("//fieldset[.//label[text()='Пароль']]//input");
    private final By registerButton = By.xpath("//button[text()='Зарегистрироваться']");
    private final By loginLink = By.xpath("//p[contains(text(),'Уже зарегистрированы?')]//a[text()='Войти']");
    private final By passwordError = By.xpath("//p[contains(text(),'Некорректный пароль')]");

    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    public void register(String name, String email, String password) {
        type(nameInput, name);
        type(emailInput, email);
        type(passwordInput, password);
        click(registerButton);
    }

    public boolean isPasswordErrorDisplayed() {
        return isDisplayed(passwordError);
    }

    public void goToLogin() {
        click(loginLink);
    }
}
