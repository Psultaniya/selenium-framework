package CommonUtility;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtil {
	
	public static String screenshot(WebDriver driver, String testName) throws IOException
	{
		String timestamp = new SimpleDateFormat("yyyyMMdd__HHmmss").format(new Date());
		String screenshotpath = System.getProperty("user.dir") + "/Screenshots/" + testName + "_" + timestamp + ".png";
		System.out.print(screenshotpath);
		
		File scr = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(scr, new File(screenshotpath));
		return screenshotpath;	
		}
}
