package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import utils.ConfigReader;
import utils.BroswerFactory;

public class TestBase {
    public static WebDriver driver;
    public static ConfigReader config;

    @BeforeMethod
    @Parameters("browser")
    public void initialization(String browser) {
        config = new ConfigReader();
        driver = BroswerFactory.createDriver(browser);

        driver.manage().window().maximize();
        int waitTime = Integer.parseInt(config.getProperty("implicitWait"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(waitTime));


        driver.get(config.getProperty("rediffUrl"));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
