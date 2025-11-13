package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProfilePage extends BasePage {

    private final By personalAccountLink = By.xpath("//a[@href='/account']");
    private final By logoutButton = By.xpath("//ul[contains(@class,'Account_list')]//button[text()='Выход']");

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    @Step("Переходим в Личный Кабинет")
    public void goToProfile() {
        click(personalAccountLink);
    }

    @Step("Нажимаем кнопку 'Выйти' на странице профиля")
    public void logout() {
        click(logoutButton);
    }

    @Step("Проверяем, отображается ли кнопка 'Выйти'")
    public boolean isLogoutButtonDisplayed() {
        return isDisplayed(logoutButton);
    }
}
