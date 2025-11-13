package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ForgotPasswordPage extends BasePage {

    private WebDriver driver;
    private WebDriverWait wait;

    private final By loginLink = By.xpath("//p[contains(text(),'Вспомнили пароль?')]//a[text()='Войти']");

    public ForgotPasswordPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Step("Переходим на страницу входа из формы восстановления пароля")
    public void goToLogin() {
        // Ждем, пока элемент появится в DOM
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(loginLink));

        // Скроллим до элемента
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", link);

        // Ждем пока элемент станет кликабельным и кликаем
        wait.until(ExpectedConditions.elementToBeClickable(link)).click();
    }
}
