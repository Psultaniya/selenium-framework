package CommonUtility;


import java.text.SimpleDateFormat;
import java.util.*;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	
	private static ExtentReports extent;
	
	public static ExtentReports getInstance() {
		
		if(extent==null)
		{
			String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
			String reportpath = System.getProperty("user.dir") + "/Reports/ExtentReport"+timestamp+".html";
			
			ExtentSparkReporter spark = new ExtentSparkReporter(reportpath);
			spark.config().setDocumentTitle("Automation Test Report");
			spark.config().setReportName("Selenium TestNG Automation");
			
			extent = new ExtentReports();
			 extent.attachReporter(spark);
			extent.setSystemInfo("Environment", "QA");
			extent.setSystemInfo("Tester","Pranav");
		}
		return extent;
	}

}
