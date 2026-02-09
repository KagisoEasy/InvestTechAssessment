package TestPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class SelectLapTopCategory {
    WebDriver driver;

    public SelectLapTopCategory(WebDriver driver) {
        this.driver = driver;
    }

    public void selectLaptopCategory() {
        List<WebElement> elements = driver.findElements(By.xpath("//*[@id=\"itemc\"]"));

        for (WebElement element : elements) {
            if (element.getText().trim().equalsIgnoreCase("Laptops")) {
                element.click();
                break;
            }
        }
    }
}
