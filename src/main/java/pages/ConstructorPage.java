package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ConstructorPage extends BasePage {

    private final By bunsTab = By.xpath("//span[text()='Булки']/..");
    private final By saucesTab = By.xpath("//span[text()='Соусы']/..");
    private final By fillingsTab = By.xpath("//span[text()='Начинки']/..");

    public ConstructorPage(WebDriver driver) {
        super(driver);
    }

    @Step("Переходим во вкладку '{tabName}'")
    public void goToTab(String tabName) {
        By tab = getTabByName(tabName);
        WebElement element = driver.findElement(tab);

        // Прокручиваем вкладку в видимую область
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);

        // Кликаем через JS, чтобы обойти ElementClickInterceptedException
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);

        // Ждём, пока вкладка станет активной
        waitUntilActive(tab);
    }

    @Step("Проверяем, что вкладка '{tabName}' активна")
    public boolean isTabActive(String tabName) {
        By tab = getTabByName(tabName);
        WebElement element = driver.findElement(tab);

        // Ждём, пока элемент получит класс активности
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(d -> element.getAttribute("class").contains("tab_tab_type_current"));

        return element.getAttribute("class").contains("tab_tab_type_current");
    }

    private void waitUntilActive(By tab) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(driver -> driver.findElement(tab).getAttribute("class").contains("tab_tab_type_current"));
    }

    private By getTabByName(String tabName) {
        switch (tabName.toLowerCase()) {
            case "булки":
                return bunsTab;
            case "соусы":
                return saucesTab;
            case "начинки":
                return fillingsTab;
            default:
                throw new IllegalArgumentException("Нет вкладки с именем: " + tabName);
        }
    }

    // --- Дополнительные методы для удобства тестов ---
    public void goToBuns() {
        goToTab("Булки");
    }

    public void goToSauces() {
        goToTab("Соусы");
    }

    public void goToFillings() {
        goToTab("Начинки");
    }

    public boolean isBunsActive() {
        return isTabActive("Булки");
    }

    public boolean isSaucesActive() {
        return isTabActive("Соусы");
    }

    public boolean isFillingsActive() {
        return isTabActive("Начинки");
    }
}
