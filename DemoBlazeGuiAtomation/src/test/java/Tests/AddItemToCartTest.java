package Tests;

import TestPages.AddProductDelli;
import TestPages.SelectLapTopCategory;
import commomethods.OpenBrowserClass;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;

import java.io.IOException;

public class AddItemToCartTest {
    WebDriver driver;
    @Before
    public void Initialising() throws IOException {
        OpenBrowserClass openBrowserClass = new OpenBrowserClass();
        driver = openBrowserClass.openBrowser();
        SelectLapTopCategory selectLapTopCategory = new SelectLapTopCategory(driver);
        selectLapTopCategory.selectLaptopCategory();
    }
    @Test
    public void addLapTopToChart() throws IOException, InterruptedException {
        AddProductDelli addProductDelli = new AddProductDelli(driver);
        addProductDelli.addToCart("Dell i7");
    }
}
