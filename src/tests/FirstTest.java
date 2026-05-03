package tests;

import org.openqa.selenium.By;
import org.testng.annotations.Listeners;
import utils.PopupHandler;
import org.testng.annotations.Test;
import base.BaseTest;

@Listeners(listeners.TestListener.class)

public class FirstTest extends BaseTest {

    @Test
    public void flipkartTest() {
        driver.get("https://www.flipkart.com");
        PopupHandler popup = new PopupHandler(driver);
        popup.closeLoginPopup();
      
        By.xpath("//input[@placeholder='Search for Products, Brands and More']");
    }
}