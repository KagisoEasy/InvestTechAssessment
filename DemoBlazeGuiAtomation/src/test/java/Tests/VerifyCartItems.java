package Tests;

import TestPages.CartItemsVerification;
import commomethods.OpenBrowserClass;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;

import java.io.IOException;

public class VerifyCartItems {

    private WebDriver driver;

    @Before
    public void setUp() throws IOException {
        OpenBrowserClass openBrowserClass = new OpenBrowserClass();
        driver = openBrowserClass.openBrowser();
    }

    @Test
    public void verifyCartItems() {
        CartItemsVerification cartItemsVerification = new CartItemsVerification(driver);
        cartItemsVerification.clickCart();
        String actualProductName = cartItemsVerification.getProductName();
        String actualPrice = cartItemsVerification.getTotalPrice();

        // Assertions
        Assert.assertEquals(actualProductName, "Dell i7 8gb", "Product name does not match!");
        Assert.assertEquals(actualPrice, "700", "Price does not match!");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
