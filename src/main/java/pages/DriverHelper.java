package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverHelper {

    private static WebDriver driver;

    public static WebDriver getDriver(String browser) {
        if (driver == null) {
            switch (browser.toUpperCase()) {
                case "CHROME":
                    // Указываем путь до chromedriver.exe
                    System.setProperty("webdriver.chrome.driver", "C:\\WebDriver\\bin\\chromedriver.exe");
                    driver = new ChromeDriver();
                    break;

                case "YANDEX":
                    // Указываем путь до yandexdriver.exe
                    System.setProperty("webdriver.chrome.driver", "C:\\WebDriver\\yandexdriver.exe");
                    driver = new ChromeDriver(); // YandexDriver наследует ChromeDriver
                    break;

                default:
                    throw new IllegalArgumentException("Браузер не поддерживается: " + browser);
            }
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}