package data_providers;

import java.util.Iterator;

import org.apache.logging.log4j.Logger;
import org.testng.annotations.DataProvider;

import Pojo.User;
import utility.CSV_Reader;
import utility.Excel_Reader;
import utility.Json_Reader;
import utility.Logger_Utility;

public class Login_Data_Provider {

		Logger logger = Logger_Utility.get_logger(this.getClass());

		@DataProvider(name="login_test_data_driven_test_json_data_provider")
		public Iterator<Object[]> login_data_provider()
		{
			logger.info("Reading login test data from JSON file");
			return Json_Reader.read_login_data_from_json();
		}

		@DataProvider(name="login_test_data_driven_test_csv_data_provider")
		public Iterator<User> csv_login_data_provider()
		{
			logger.info("Reading login test data from CSV file");
			return CSV_Reader.read_csv();
		}

		@DataProvider(name="login_test_data_driven_test_excel_data_provider")
		public Iterator<User> excel_login_data_provider()
		{
			logger.info("Reading login test data from Excel file");
			return Excel_Reader.read_excel();
		}

	}


