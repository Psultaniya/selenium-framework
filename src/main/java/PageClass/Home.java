package PageClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Home {
	
	WebDriver driver ;
	
	@FindBy(xpath = "//input[contains(@class,'yt-searchbox-input')]")
	WebElement Searchf;
	
	@FindBy(xpath = "//button[@class='ytSearchboxComponentSearchButton']")
	WebElement SearchI;
	
	public Home(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
		public void SearchKeyword(String Title)
		{
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
	        wait.until(ExpectedConditions.elementToBeClickable(Searchf)).click();
			Searchf.sendKeys(Title);
			SearchI.click();
		}
	}
		
