package pages;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import constants.Browser;
import utility.Browser_Utility;
import utility.Json_Reader;
import utility.Logger_Utility;

public final class Login_Page extends Browser_Utility{
	
	Logger logger = Logger_Utility.get_logger(this.getClass());
	String url;
	
	public Login_Page(Browser browser_name,boolean is_head_less) {
		super(browser_name,is_head_less);
		logger.info("Initializing Login_Page");
		url = Json_Reader.read_json().getUrl();
		logger.info("Opening application URL : " + url);
		go_to_website(url);
		logger.info("Maximizing browser window");
		maximize_window();
		logger.info("Login_Page loaded successfully");
	}
	
	public Login_Page(WebDriver driver) {
		super(driver);
		logger.info("Initializing Login_Page");
		url = Json_Reader.read_json().getUrl();
		logger.info("Opening application URL : " + url);
		go_to_website(url);
		logger.info("Maximizing browser window");
		maximize_window();
		logger.info("Login_Page loaded successfully");
	}
	
	// LOGIN PAGE LOCATORS

	public static final By USER_NAME_LOCATOR =By.xpath("//input[@placeholder='Username']");
	public static final By PASSWORD_LOCATOR =By.xpath("//input[@placeholder='Password']");
	public static final By LOGIN_BTN_LOCATOR =By.xpath("//button[normalize-space()='Login']");
	public static final By ERROR_MSG_FOR_INVALID_LOGIN =By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text']");


	// VALID LOGIN
	public Dashboard_Page do_login_with_valid_credential(String usernmae,String Password)
	{
		logger.info("Starting valid login process");

		wait_for_element_visibility(USER_NAME_LOCATOR);
		logger.info("Username field is visible");

		clear_the_existing_test(USER_NAME_LOCATOR);
		logger.info("Username field cleared");

		fill_data(USER_NAME_LOCATOR, usernmae);
		logger.info("Entered username : " + usernmae);

		clear_the_existing_test(PASSWORD_LOCATOR);
		logger.info("Password field cleared");

		fill_data(PASSWORD_LOCATOR, Password);
		logger.info("Entered password");

		click_on(LOGIN_BTN_LOCATOR);
		logger.info("Clicked on Login button");

		logger.info("Login completed successfully. Navigating to Dashboard Page");

		return new Dashboard_Page(getDriver());
	}


	// INVALID LOGIN
	public void do_login_with_invalid_credential(String usernmae,String Password,String expected_error_message)
	{
		logger.info("Starting invalid login validation");

		wait_for_element_visibility(USER_NAME_LOCATOR);
		logger.info("Username field is visible");

		clear_the_existing_test(USER_NAME_LOCATOR);
		logger.info("Username field cleared");

		fill_data(USER_NAME_LOCATOR, usernmae);
		logger.info("Entered username : " + usernmae);

		clear_the_existing_test(PASSWORD_LOCATOR);
		logger.info("Password field cleared");

		fill_data(PASSWORD_LOCATOR, Password);
		logger.info("Entered password");

		click_on(LOGIN_BTN_LOCATOR);
		logger.info("Clicked on Login button");

		wait_for_element_visibility(ERROR_MSG_FOR_INVALID_LOGIN);
		logger.info("Error message displayed");

		String actual_error_message =get_visible_text(ERROR_MSG_FOR_INVALID_LOGIN);

		logger.info("Actual Error Message : "+ actual_error_message);

		logger.info("Expected Error Message : "+ expected_error_message);

		Assert.assertEquals(actual_error_message,expected_error_message,
		"The actual error message is "+ actual_error_message+ " and the expected error message is "+ expected_error_message);

		logger.info("Error message validation passed successfully");

	}

}
