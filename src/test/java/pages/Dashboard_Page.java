package pages;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import utility.Browser_Utility;
import utility.Logger_Utility;

public final class Dashboard_Page extends Browser_Utility{
	
	Logger logger = Logger_Utility.get_logger(this.getClass());

	public Dashboard_Page(WebDriver driver) {
		super(driver);
		logger.info("Initializing Dashboard_Page");
	}

	public static final By BAHSBOARD_TEXT_LOCATOR =
			By.xpath("//h6[normalize-space()='Dashboard']");

	public void validate_dashboard_text(String expected_text)
	{
		logger.info("Starting dashboard text validation");

		wait_for_element_visibility(BAHSBOARD_TEXT_LOCATOR);
		logger.info("Dashboard text element is visible");

		String actual_test = get_visible_text(BAHSBOARD_TEXT_LOCATOR);

		logger.info("Actual dashboard text : " + actual_test);
		logger.info("Expected dashboard text : " + expected_text);

		Assert.assertEquals(
				actual_test,
				expected_text,
				"Test Failed- actual and expected did not matched");

		logger.info("Dashboard text validation completed successfully");
	}

}
