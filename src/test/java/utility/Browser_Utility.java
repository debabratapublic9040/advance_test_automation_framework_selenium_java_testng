package utility;

import static constants.Browser.CHROME;
import static constants.Browser.EDGE;
import static constants.Browser.FIREFOX;
import static constants.Browser.SAFARI;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.safari.SafariOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import constants.Browser;

public abstract class Browser_Utility {

	private static ThreadLocal<WebDriver> driver = new ThreadLocal<WebDriver>();
	Logger logger = Logger_Utility.get_logger(this.getClass());

	public Browser_Utility(WebDriver driver) {
		super();
		this.driver.set(driver);
		logger.info("Browser_Utility initialized with WebDriver instance");
	}

	public Browser_Utility(Browser browser_name, boolean is_head_less) {

		logger.info("Initializing browser : " + browser_name);

		if (browser_name == CHROME) {

			if (is_head_less == true) 
			{
				ChromeOptions chrome_options=new ChromeOptions();
				chrome_options.addArguments("--Headless=old");
				chrome_options.addArguments("--Window-size=1920,1080");
				driver.set(new ChromeDriver(chrome_options));
			} 
			else 
			{
				logger.info("Launching Chrome browser");
				driver.set(new ChromeDriver());
				logger.info("Chrome browser launched successfully");
			}

		} 
		else if (browser_name == EDGE) 
		{

			if (is_head_less == true) 
			{
				EdgeOptions edge_options=new EdgeOptions();
				edge_options.addArguments("--Headless=old");
				driver.set(new EdgeDriver(edge_options));
			} 
			else 
			{
				logger.info("Launching Edge browser");
				driver.set(new EdgeDriver());
				logger.info("Edge browser launched successfully");
			}

		} 
		else if (browser_name == FIREFOX) 
		{

			if (is_head_less == true) 
			{
				FirefoxOptions firefox_options=new FirefoxOptions();
				firefox_options.addArguments("--Headless=old");
				driver.set(new FirefoxDriver(firefox_options));
			} 
			else 
			{
				logger.info("Launching Firefox browser");
				driver.set(new FirefoxDriver());
				logger.info("Firefox browser launched successfully");
			}

		} 
		else if (browser_name == SAFARI) 
		{

			if (is_head_less == true) 
			{
				SafariOptions safari_options=new SafariOptions();
				driver.set(new SafariDriver(safari_options));
			} 
			else 
			{
				logger.info("Launching Safari browser");
				driver.set(new SafariDriver());
				logger.info("Safari browser launched successfully");
			}

		} 
		else if (browser_name == null) 
		{

			logger.error("Browser name cannot be null");
			throw new IllegalArgumentException("Browser name cannot be null or blank");

		} 
		else 
		{

			logger.error("Invalid browser name provided : " + browser_name);
			System.out.println("Please provide the correct browser name....chrome, edge, firefox & safari");
		}
	}

	// USING GETTER METHOD TO GET DRIVER IN OTHER CLASSES
	public WebDriver getDriver() {
		logger.info("Returning WebDriver instance");
		return driver.get();
	}

	// OPEN THE URL
	public void go_to_website(String url) {
		driver.get().get(url);
	}

	// MAXIMIZE THE WINDOW
	public void maximize_window() {
		driver.get().manage().window().maximize();
	}

	// CLICK ON THE ELEMENT
	public void click_on(By locator) {
		WebElement web_element = driver.get().findElement(locator);
		web_element.click();
	}

	// CLEAR THE EXISTING TEXT
	public void clear_the_existing_test(By locator) {
		WebElement web_element = driver.get().findElement(locator);
		web_element.clear();
	}

	// FILL THE TEXT FIELD
	public void fill_data(By locator, String value) {
		WebElement web_element = driver.get().findElement(locator);
		web_element.sendKeys(value);
	}

	// CLOSE THE BROWSER
	public static void close_browser() {
		driver.get().close();
	}

	// QUIT THE BROWSER
	public static void quit_browser() {
		driver.get().quit();
	}

	// GET TEXT
	public String get_visible_text(By locator) {
		WebElement web_element = driver.get().findElement(locator);
		String text = web_element.getText();
		return text;
	}

	public WebElement wait_for_element_visibility(By locator) {
		WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(10));
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		return element;
	}

	public WebElement wait_for_element_clickable(By locator) {
		WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(10));
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
		return element;
	}

	public String take_screenshot(String name) {

		String path = System.getProperty("user.dir") + "//screenshots//" + name + "_"
				+ Date_Time_Stamp_Utility.get_timestamp() + ".png";
		File target_file = new File(path);
		TakesScreenshot screenshot = (TakesScreenshot) driver.get();
		File source_screenshot = screenshot.getScreenshotAs(OutputType.FILE);
		try {
			FileUtils.copyFile(source_screenshot, target_file);
		} catch (IOException e) {
			e.printStackTrace();
		}

		return path;
	}

}

