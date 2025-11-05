package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MainPage extends BasePage {

    @FindBy(xpath = "//button[text()='Войти в аккаунт']")
    private WebElement loginButton;

    @FindBy(xpath = "//a[text()='Личный кабинет']")
    private WebElement profileButton;

    @FindBy(xpath = "//span[text()='Конструктор']")
    private WebElement constructorTab;

    public MainPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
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
