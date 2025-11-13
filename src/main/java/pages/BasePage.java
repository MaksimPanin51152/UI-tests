package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    // Увеличенный таймаут по умолчанию до 20 секунд
    private static final int DEFAULT_TIMEOUT = 20;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
    }

    /** Кликаем по элементу после ожидания, что он кликабельный */
    @Step("Кликаем по элементу WebElement")
    protected void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    /** Кликаем по элементу, найденному через By */
    @Step("Кликаем по элементу по локатору: {0}")
    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    /** Ввод текста в элемент после ожидания видимости */
    @Step("Вводим текст в WebElement")
    protected void type(WebElement element, String text) {
        WebElement el = wait.until(ExpectedConditions.visibilityOf(element));
        el.clear();
        el.sendKeys(text);
    }

    /** Ввод текста через локатор By */
    @Step("Вводим текст в элемент по локатору: {0}")
    protected void type(By locator, String text) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        el.clear();
        el.sendKeys(text);
    }

    /** Получаем текст элемента после ожидания видимости */
    @Step("Получаем текст из WebElement")
    protected String getText(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element)).getText();
    }

    /** Проверяем, что элемент отображается на странице */
    @Step("Проверяем отображение WebElement")
    protected boolean isDisplayed(WebElement element) {
        try {
            return wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /** Проверяем, что элемент по локатору отображается */
    @Step("Проверяем отображение элемента по локатору: {0}")
    protected boolean isDisplayed(By locator) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /** Универсальный метод выбора элемента из списка через текст */
    @Step("Выбираем опцию '{1}' в выпадающем списке по локатору: {0}")
    protected void selectOption(By dropdownLocator, String optionText, String optionPattern) {
        click(dropdownLocator);
        By option = By.xpath(String.format(optionPattern, optionText));
        click(option);
    }
}
