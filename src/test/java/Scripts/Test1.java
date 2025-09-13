package Scripts;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Test1 {

    @SuppressWarnings("deprecation")
	public static void main(String[] args) {
               //System.setProperty("webdriver.chrome.driver", "C:\\BrowserDriver\\chromedriver.exe");
        
        // Create an instance of ChromeDriver
        WebDriver driver = new ChromeDriver(); // better to use WebDriver reference

        // Open Google
        driver.get("https://www.youtube.com/");
        WebElement search = driver.findElement(By.xpath("//input[@class='ytSearchboxComponentInput yt-searchbox-input title']"));
        search.click();
        search.sendKeys("Selenium with Java");
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@class='ytSearchboxComponentSearchButton']"))).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//span[text()='Selenium with Java (Full Crash Course)']")));
        System.out.println("Through link = ");
        List<WebElement> s1 = driver.findElements(By.tagName("link"));
        for(int i =0;i<s1.size();i++)
        {
        	String url = s1.get(i).getAttribute("href");
        	System.out.println(url);
        }
        System.out.println("Through a = ");
        List<WebElement> s2 = driver.findElements(By.tagName("a"));
        for(int i =0;i<s2.size();i++)
        {
        	String url = s2.get(i).getAttribute("href");
        	System.out.println(url);
        }
        driver.quit();
}
}
