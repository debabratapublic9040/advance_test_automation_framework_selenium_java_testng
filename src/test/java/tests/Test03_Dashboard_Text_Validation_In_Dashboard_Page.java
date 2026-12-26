package tests;

import constants.Browser;
import pages.Login_Page;

public class Test03_Dashboard_Text_Validation_In_Dashboard_Page {
	
	public static void main(String[] args) {
		Login_Page loginPage=new Login_Page(Browser.CHROME,true);
		loginPage.do_login_with_valid_credential("Admin","admin123").validate_dashboard_text("Dashboard");	
	}

}
