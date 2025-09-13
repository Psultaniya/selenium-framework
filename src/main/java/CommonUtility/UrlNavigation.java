package CommonUtility;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UrlNavigation {

    @SuppressWarnings("deprecation")
    public static WebDriver initializeDriver() throws IOException {
               //System.setProperty("webdriver.chrome.driver", "C:\\BrowserDriver\\chromedriver.exe");
    	Properties properties = new Properties();
    	FileInputStream inutstream = new FileInputStream("C:\\Eclipse-Workspace\\SeleniumTRAINING\\Project1\\src\\test\\resources\\Common.properties");
    	properties.load(inutstream);
        // Create an instance of ChromeDriver
        WebDriver driver = new ChromeDriver(); // better to use WebDriver reference
        driver.get(properties.getProperty("url"));
        return driver;
}
    }
