package tests;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.TestBase;
import pages.Home;
import pages.Registration;
import java.time.Duration;
import java.util.Set;

public class AllTests extends TestBase {
    
    @Test
    public void validateTermsPage() {
        Home homePage = new Home(driver);
        Registration regPage = new Registration(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        
        homePage.clickCreateAccount();
        
        
        wait.until(ExpectedConditions.titleContains("Rediffmail Free Unlimited Storage"));
        Assert.assertTrue(regPage.getPageTitle().contains("Rediffmail Free Unlimited Storage"), "Title mismatch!");

        
        String parentWindow = driver.getWindowHandle();
        regPage.scrollToBottom();
        regPage.clickTermsLink();

        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        Set<String> allWindows = driver.getWindowHandles();
        regPage.printAllLinks();
        for (String window : allWindows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                driver.manage().window().maximize();
                System.out.println("Terms Page Title: " + driver.getTitle());
                break;
            }
        }
        
        Assert.assertEquals(driver.getTitle(), "Terms and Conditions");
    }
}