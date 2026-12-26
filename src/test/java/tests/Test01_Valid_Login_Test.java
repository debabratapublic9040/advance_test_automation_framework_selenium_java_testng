package tests;

import org.apache.logging.log4j.Logger;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import constants.Env;
import utility.Logger_Utility;

@Listeners(listeners.Test_Listener.class)
public class Test01_Valid_Login_Test extends Test_Base {

	Logger logger = Logger_Utility.get_logger(this.getClass());

	@Test(description = "Login Test with correct username and password", groups = { "e2e", "sanity", "smoke",
			"regression" }, retryAnalyzer = listeners.My_Retry_Analyzer.class)

	public void valid_login_test() {
		logger.info("Executing valid login with username : Admin");
		loginPage.do_login_with_valid_credential(utility.Properties_Reader.get_property(Env.QA, "username"),
				utility.Properties_Reader.get_property(Env.QA, "password"));
		logger.info("Valid login executed successfully");
	}

}
