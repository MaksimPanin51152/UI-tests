package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage extends BasePage {

    private final By loginButton = By.xpath("//button[text()='Войти в аккаунт']");
    private final By profileButton = By.xpath("//a[@href='/account']");
    private final By constructorTab = By.xpath("//span[text()='Конструктор']");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    public void clickLogin() {
        click(loginButton);
    }

    public void goToProfile() {
        click(profileButton);
    }

    public void goToConstructor() {
        click(constructorTab);
    }
}
