package CommonUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.TestListenerAdapter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class TestListner extends TestListenerAdapter implements ITestListener  {
	
	static {
	    System.out.println("=== TestListner CLASS LOADED ===");
	}
	
	private static ExtentReports extent = ExtentManager.getInstance();
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	
	
	@Override
	public void onTestStart(ITestResult result) {
		
		ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
	}
	
	 @Override
	    public void onTestSuccess(ITestResult result) {
	        test.get().log(Status.PASS, "Test passed");
	    }
	 
	@Override
	public void onTestFailure(ITestResult result)
	{
		test.get().log(Status.FAIL, "Test failed: " + result.getThrowable());
		
		 System.out.println("=== Listener Triggered for Test Failure: " + result.getName() + " ===");
		Object testClass = result.getInstance();
		//WebDriver driver = ((WebDriverProvider) testClass).getDriver();
		if (testClass instanceof WebDriverProvider) {
		try {
			String path = ScreenshotUtil.screenshot(((WebDriverProvider) testClass).getDriver(),
                    result.getMethod().getMethodName());
			test.get().addScreenCaptureFromPath(path);
		} catch (IOException e) {
			e.printStackTrace();
		}}
	}
    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().log(Status.SKIP, "Test skipped");
    }
    @Override
    public void onFinish(org.testng.ITestContext context) {
        System.out.println("=== Test Execution Finished: Flushing Extent Report ===");
        extent.flush();
    }

}
 	