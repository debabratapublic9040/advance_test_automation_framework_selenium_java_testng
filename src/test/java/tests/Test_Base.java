package tests;

import static constants.Browser.CHROME;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import constants.Browser;
import pages.Login_Page;
import utility.Browser_Utility;
import utility.Lambda_Test_Utility;
import utility.Logger_Utility;

public class Test_Base {
	
	protected Login_Page loginPage;
	Logger logger=Logger_Utility.get_logger(this.getClass());
	private boolean is_lambda_Test;
	
	@Parameters({"browser","is_headless","is_lambda_Test"})
	@BeforeMethod(description="lunch the browser through base class")
	public void setup( 
			@Optional("chrome") String browser,
			@Optional("true") boolean is_headless,
			@Optional("false") boolean is_lambda_Test,
			ITestResult result)
	{
		this.is_lambda_Test=is_lambda_Test;
		WebDriver lambda_driver;
		if(is_lambda_Test)
		{
			lambda_driver=Lambda_Test_Utility.initialize_lambda_test_session(browser, result.getMethod().getMethodName());
			loginPage=new Login_Page(lambda_driver);
		}
		else
		{
		loginPage=new Login_Page(Browser.valueOf(browser.toUpperCase()),is_headless);
		}
	}
	
	public Browser_Utility get_instance()
	{
		return loginPage;
	}
	
	@AfterMethod(description="close the browser")
	public void tear_down()
	{
		if(is_lambda_Test)
		{
			Lambda_Test_Utility.quit_session();
		}
		else
		{
		Browser_Utility.quit_browser();
		}
	}
	
	

}
