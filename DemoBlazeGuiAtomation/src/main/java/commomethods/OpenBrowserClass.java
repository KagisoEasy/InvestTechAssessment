package commomethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

//Class created for common purposes
public class OpenBrowserClass {
    WebDriver driver;
    Properties properties = new Properties();
    FileReader fileReader;

    public WebDriver openBrowser() throws IOException {
        fileReader = new FileReader("C:\\Users\\x482984\\Documents\\practiceInterview\\DemoBlazeGuiAtomation\\src\\main\\resources\\testVariable.properties");
        properties.load(fileReader);
        if (properties.getProperty("browser").equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get(properties.getProperty("url"));
        } else if (properties.getProperty("browser").equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        }
        return driver;
    }

    public void closeBrowser() {
        driver.close();
        driver.quit();
    }


}
