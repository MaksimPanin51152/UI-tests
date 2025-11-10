package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By emailInput = By.xpath("//fieldset[.//label[text()='Email']]//input");
    private final By passwordInput = By.xpath("//fieldset[.//label[text()='Пароль']]//input");
    private final By loginButton = By.xpath("//button[text()='Войти']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String email, String password) {
        type(emailInput, email);
        type(passwordInput, password);
        click(loginButton);
    }

    public String getEmail() {
        return driver.findElement(emailInput).getAttribute("value");
    }

    public String getPassword() {
        return driver.findElement(passwordInput).getAttribute("value");
    }
}
