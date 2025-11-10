package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProfilePage extends BasePage {

    private final By logoutButton = By.xpath("//button[text()='Выйти']");

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    public void logout() {
        click(logoutButton);
    }

    public boolean isLogoutButtonDisplayed() {
        return isDisplayed(logoutButton);
    }
}

