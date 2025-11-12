package org.wipro.automation.saucedemo.testcases;

import org.testng.annotations.Test;
import org.wipro.automation.saucedemo.base.InitiateBrowser;
import org.wipro.automation.saucedemo.pages.LoginPage;
import org.wipro.automation.saucedemo.pages.SignupPage;

public class SignUpScenario extends InitiateBrowser
{
	//WebDriver driver; (parent class)

	@Test
	public void validate_valid_signup_functionality() throws Exception
	{
		
		SignupPage sign = new SignupPage(driver);
		
		sign.click_createnewaccountbttn();
		sign.enter_firstname("John");
		sign.enter_lastname("Lee");
		sign.select_dob_day("23");
		sign.select_dob_month("Aug");
		sign.select_dob_year("2020");
		
		sign.click_female_gender();
		sign.enter_username("johnlee@gmail.com");
		sign.enter_password("bjbjb678");
		sign.click_signupbttn();
		
		LoginPage login = new LoginPage(driver);	
	
		login.enter_username("johnlee@gmail.com");
		login.enter_password("bjbjb678");
		login.click_loginbttn();
		
	}
	
	
}
