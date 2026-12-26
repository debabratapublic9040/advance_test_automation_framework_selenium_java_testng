package utility;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Lambda_Test_Utility{
	
	public static final String HUB_URL = "https://hub.lambdatest.com/wd/hub";
	public static ThreadLocal<WebDriver> driver_local =new ThreadLocal<WebDriver>();
	public static ThreadLocal<DesiredCapabilities> capabilities_local =new ThreadLocal<DesiredCapabilities>();
	
	public static WebDriver initialize_lambda_test_session(String browser, String test_name)
	{
		
		DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("browserName", browser);
        capabilities.setCapability("browserVersion", "latest");
        Map<String, Object> ltOptions = new HashMap<>();
        ltOptions.put("user", "debabratapublic");
        ltOptions.put("accessKey", "LT_ismlopwOQBGYzIJKqSaLTO0iUppG58mUnYbEEgShgYPTthh");
        ltOptions.put("build", "Selenium 4");
        ltOptions.put("name", test_name);
        ltOptions.put("platformName", "Windows 10");
        ltOptions.put("seCdp", true);
        ltOptions.put("selenium_version", "latest");
        capabilities.setCapability("LT:Options", ltOptions);
        capabilities_local.set(capabilities);
        WebDriver driver = null;
		try {
			driver = new RemoteWebDriver(new URL(HUB_URL), capabilities_local.get());
		} catch (MalformedURLException e) {
			e.printStackTrace();
		}
       driver_local.set(driver);
       
       return driver_local.get();
		
	}
	
	
	public static void quit_session()
	{
		
		if(driver_local!=null)
		{
			driver_local.get().quit();
		}
		
	}


}
