package TestPages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddProductDelli {
    private WebDriver driver;
    private By productContainer = By.id("tbodyid"); // Parent container for products
    private By productLink = By.xpath(".//div/a");  // Relative XPath to product link inside container
    private By addToCartButton = By.xpath("//*[@id=\"tbodyid\"]/div[2]/div/a"); // Replace with actual selector
    public AddProductDelli(WebDriver driver) {
        this.driver = driver;
    }

    public void addToCart(String productName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


        // Find the product link using a dynamic XPath based on product name
        By dynamicProductLink = By.xpath("//div[@id='tbodyid']//a[contains(text(), '" + productName + "')]");

        // Scroll the product into view
        WebElement productElement = wait.until(ExpectedConditions.elementToBeClickable(dynamicProductLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", productElement);

        // Click the product link
        productElement.click();
        WebElement cartButton = wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", cartButton);
        cartButton.click();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();

    }
}
