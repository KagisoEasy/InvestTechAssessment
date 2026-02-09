package TestPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartItemsVerification{

    private WebDriver driver;

    private By cartLink = By.xpath("//*[@id='cartur']");
    private By productName = By.xpath("//*[@id='tbodyid']/tr/td[2]");
    private By totalPrice = By.xpath("//*[@id='totalp']");

    public CartItemsVerification(WebDriver driver) {
        this.driver = driver;
    }

    public void clickCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
    }

    public String getProductName() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).getText();
    }

    public String getTotalPrice() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(totalPrice)).getText();
    }
}
