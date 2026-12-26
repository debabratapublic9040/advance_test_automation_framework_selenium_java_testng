package tests;

import static constants.Browser.CHROME;

import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Pojo.User;
import pages.Login_Page;
import utility.Logger_Utility;

public class Test04_Login_Data_Driven_Test {

	Login_Page loginPage;
	Logger logger = Logger_Utility.get_logger(this.getClass());

	@BeforeMethod(description = "lunch the browser through base class")
	public void steup() {
		loginPage = new Login_Page(CHROME,true);
	}

	// Data Driven Testing through Json
//    @Test(description="Data Driven Login Test", groups= {"e2e","sanity","smoke","regression"},
//    dataProviderClass=data_providers.Login_Data_Provider.class, 
//    dataProvider = "login_test_data_driven_test_json_data_provider",
//    retryAnalyzer=listeners.My_Retry_Analyzer.class)

	// Data Driven Testing through Csv
//     @Test(description="Data Driven Login Test", groups= {"e2e","sanity","smoke","regression"},
//     dataProviderClass=data_providers.Login_Data_Provider.class, 
//     dataProvider = "login_test_data_driven_test_csv_data_provider",
//     retryAnalyzer=listeners.My_Retry_Analyzer.class)

	// Data Driven Testing through Excel
	@Test(description = "Data Driven Login Test", groups = { "e2e", "sanity", "smoke","regression" },
			dataProviderClass = data_providers.Login_Data_Provider.class,
			dataProvider = "login_test_data_driven_test_excel_data_provider",
			retryAnalyzer = listeners.My_Retry_Analyzer.class)
	public void login_data_driven_test(User user) {

		logger.info("Starting data driven login test");
		logger.info("Executing login with username : " + user.getUser_name());
		loginPage.do_login_with_valid_credential(user.getUser_name(),user.getPassword());
		logger.info("Login executed successfully for username : " + user.getUser_name());
        //Assert.assertTrue(false);
	}

}
