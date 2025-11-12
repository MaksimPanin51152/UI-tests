package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage extends BasePage {

    private final By loginButton = By.xpath("//button[text()='Войти в аккаунт']");
    private final By profileButton = By.xpath("//a[@href='/account']");
    private final By constructorTab = By.xpath("//span[text()='Конструктор']");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Step("Нажимаем кнопку 'Войти в аккаунт'")
    public void clickLogin() {
        click(loginButton);
    }

    @Step("Переходим в личный кабинет")
    public void goToProfile() {
        click(profileButton);
    }

    @Step("Переходим во вкладку 'Конструктор'")
    public void goToConstructor() {
        click(constructorTab);
    }
}
