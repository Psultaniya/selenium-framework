package Scripts;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import CommonUtility.UrlNavigation;
import CommonUtility.WebDriverProvider;
import CommonUtility.WriteInExcel;
import PageClass.Home;

public class Test2_SearchUsingPage implements WebDriverProvider {
	
	WebDriver driver;
	Home home;
	
	@BeforeClass
	public void setup() throws IOException {
		
		  System.out.println("=== Inside BeforeClass ===");
		    driver = UrlNavigation.initializeDriver();
		    System.out.println("=== Driver Initialized ===");
		    home = new Home(driver);
		    System.out.println("=== Home Page Object Created ===");
	}
	
	@Test
	public void Search() throws IOException {
		
	home.SearchKeyword("Selenium with Java");
	
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
	wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//span[contains(text(),'Selenium')]")));
	
	List<WebElement> link = driver.findElements(By.xpath("//span[contains(.,'Selenium')]"));
	System.out.println("Found elements: " + link.size());
	String path = "C:\\Eclipse-Workspace\\SeleniumTRAINING\\Project1\\Excel\\aqw.xlsx";
	WriteInExcel.set(path   , "Videotitles8");
	for(int i=0;i<link.size();i++)
	{
		String temp = link.get(i).getText();
		WriteInExcel.Write(i, 0, temp);
	}
	}
	
	@Test
	public void forceFail() {
	    Assert.fail("Forcing failure to check listener");
	}
	
	public WebDriver getDriver() {
		
		return driver;
	}
	
	}
