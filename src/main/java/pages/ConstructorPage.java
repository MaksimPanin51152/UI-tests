package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ConstructorPage extends BasePage {

    private final By bunsTab = By.xpath("//span[text()='Булки']/..");
    private final By saucesTab = By.xpath("//span[text()='Соусы']/..");
    private final By fillingsTab = By.xpath("//span[text()='Начинки']/..");

    public ConstructorPage(WebDriver driver) {
        super(driver);
    }

    public void goToBuns() {
        click(bunsTab);
        waitUntilActive(bunsTab);
    }

    public void goToSauces() {
        click(saucesTab);
        waitUntilActive(saucesTab);
    }

    public void goToFillings() {
        click(fillingsTab);
        waitUntilActive(fillingsTab);
    }

    private void waitUntilActive(By tab) {
        wait.until(driver -> driver.findElement(tab).getAttribute("class").contains("tab_tab_type_current__2BEPc"));
    }

    public boolean isBunsActive() {
        return driver.findElement(bunsTab).getAttribute("class").contains("tab_tab_type_current__2BEPc");
    }

    public boolean isSaucesActive() {
        return driver.findElement(saucesTab).getAttribute("class").contains("tab_tab_type_current__2BEPc");
    }

    public boolean isFillingsActive() {
        return driver.findElement(fillingsTab).getAttribute("class").contains("tab_tab_type_current__2BEPc");
    }
}
