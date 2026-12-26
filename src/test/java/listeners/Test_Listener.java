package listeners;

import java.util.Arrays;

import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.Status;

import tests.Test_Base;
import utility.Browser_Utility;
import utility.Date_Time_Stamp_Utility;
import utility.Extent_Report_Utility;
import utility.Logger_Utility;

public class Test_Listener implements ITestListener{
	
	Logger logger=Logger_Utility.get_logger(this.getClass());
	
	public void onStart(ITestContext context) {
		 logger.info("Test suite started");
		 Extent_Report_Utility.setup_spark_reporter(Date_Time_Stamp_Utility.get_timestamp());
	  }
	
	public void onTestStart(ITestResult result) {
		logger.info(result.getMethod().getMethodName()+" Test Method Started");
		logger.info("Test Description: "+result.getMethod().getDescription());
		logger.info("Test belongs to "+Arrays.toString(result.getMethod().getGroups()));
		Extent_Report_Utility.create_extent_test(result.getMethod().getMethodName());
	  }
	
	public void onTestSuccess(ITestResult result) {
		logger.info(result.getMethod().getMethodName()+" "+"method PASSED");
		Extent_Report_Utility.get_test().log(Status.PASS, result.getMethod().getMethodName()+" "+"method PASSED");
	  }
	
	public void onTestFailure(ITestResult result) {
		logger.error(result.getMethod().getMethodName()+" "+"method FAILED");
		logger.error(result.getThrowable().getMessage());
		Extent_Report_Utility.get_test().log(Status.FAIL, result.getMethod().getMethodName()+" "+"method FAILED ");
		Extent_Report_Utility.get_test().log(Status.FAIL,result.getThrowable().getMessage());
		Object instance=result.getInstance();
		Browser_Utility browser_utility=((Test_Base)instance).get_instance();
		logger.info("Capturing the screenshot for the failed test case");
		String screenshot_path=browser_utility.take_screenshot(result.getMethod().getMethodName());
		logger.info("Attaching the screenshot in the HTML file");
		Extent_Report_Utility.get_test().addScreenCaptureFromPath(screenshot_path);
	  }

	public void onTestSkipped(ITestResult result) {
		logger.warn(result.getMethod().getMethodName()+" "+"method SKIPPED");
		Extent_Report_Utility.get_test().log(Status.SKIP, result.getMethod().getMethodName()+" "+"method SKIPPED ");
	  }

	public void onFinish(ITestContext context) {
	    logger.info("Test suite completed");
	    Extent_Report_Utility.flux_report();
	  }

}
