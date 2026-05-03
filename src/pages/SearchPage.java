package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class SearchPage {

    WebDriver driver;
    WebDriverWait wait;

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Close popup
    public void closePopup() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//button[contains(text(),'✕')]")
            )).click();
        } catch (Exception e) {
            System.out.println("Popup not displayed");
        }
    }

    // Enter search
    public void searchProduct(String product) {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    	WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
    	        By.xpath("//input[@placeholder='Search for Products, Brands and More']")
    	));

        searchBox.clear();
        searchBox.sendKeys(product);
        searchBox.sendKeys(Keys.ENTER);
    }

    // Check results
    public boolean isResultDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'_4rR01T')]")
            ));

            return true;

        } catch (Exception e) {
            return false;
        }
    }
}