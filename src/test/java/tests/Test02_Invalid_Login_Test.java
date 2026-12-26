package tests;

import constants.Browser;
import pages.Login_Page;

public class Test02_Invalid_Login_Test {

public static void main(String[] args) {
		
		
		Login_Page loginPage=new Login_Page(Browser.CHROME,true);
		loginPage.do_login_with_invalid_credential("Adminn","admin1234","Invalid credentials");
	}

}

