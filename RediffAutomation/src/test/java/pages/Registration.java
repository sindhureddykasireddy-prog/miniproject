package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class Registration {
    WebDriver driver;

    By links = By.tagName("a");
    By terms = By.xpath("//a[contains(@href, 'terms_win')]");

    public Registration(WebDriver driver) {
        this.driver = driver;
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public void printAllLinks() {
        List<WebElement> AllLinks = driver.findElements(links);
        System.out.println("Total links: " + AllLinks.size());
        for (WebElement link : AllLinks) {
            System.out.println(link.getText());
        }
    }
    
    public void scrollToBottom() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }
    
    public void clickTermsLink() {
        WebElement element = driver.findElement(terms);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        
    }
}