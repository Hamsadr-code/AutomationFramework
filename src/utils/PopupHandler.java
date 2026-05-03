package utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PopupHandler {

    WebDriver driver;

    public PopupHandler(WebDriver driver) {
        this.driver = driver;
    }

    public void closeLoginPopup() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(text(),'✕')]")
            )).click();

        } catch (Exception e) {
            System.out.println("Popup not found");
        }
    }
}