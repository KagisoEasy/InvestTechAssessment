package Tests;

import TestPages.SelectLapTopCategory;
import commomethods.OpenBrowserClass;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;

import java.io.IOException;

public class SelectCategoryLapTop {
    WebDriver driver;
    @Before
    public void Initialising() throws IOException {
        OpenBrowserClass openBrowserClass = new OpenBrowserClass();
        driver = openBrowserClass.openBrowser();
    }
    @Test
    public void selectCategory() throws IOException {
        SelectLapTopCategory selectLapTopCategory = new SelectLapTopCategory(driver);
        selectLapTopCategory.selectLaptopCategory();
    }
    @After
    public void closeBrowser(){
        driver.close();
        driver.quit();
    }

}
