package tests;

import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import pages.DriverHelper;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class BaseTest {

    protected WebDriver driver;

    // Указываем браузер, который хотим использовать
    private final String browser = "YANDEX"; // или "CHROME"

    @Before
    public void setUp() {
        driver = DriverHelper.getDriver(browser); // <- вот так вызываем

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://stellarburgers.education-services.ru/");
    }

    @After
    public void tearDown() {
        DriverHelper.quitDriver(); // закрываем драйвер через DriverHelper
    }
}
