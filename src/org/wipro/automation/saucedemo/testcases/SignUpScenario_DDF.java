package org.wipro.automation.saucedemo.testcases;

import org.testng.annotations.Test;
import org.wipro.automation.saucedemo.base.InitiateBrowser;
import org.wipro.automation.saucedemo.pages.LoginPage;
import org.wipro.automation.saucedemo.pages.SignupPage;
import org.wipro.automation.saucedemo.testdata.DataGenerator;

public class SignUpScenario_DDF extends InitiateBrowser
{
	//WebDriver driver; (parent class)

	@Test(dataProvider="signup", dataProviderClass=DataGenerator.class)
	public void validate_valid_signup_functionality(String firstname, String lastname, String year, String username, String password) throws Exception
	{
		
		SignupPage sign = new SignupPage(driver);
		
		sign.click_createnewaccountbttn();
		sign.enter_firstname(firstname);
		sign.enter_lastname(lastname);
		sign.select_dob_day("23");
		sign.select_dob_month("Aug");
		sign.select_dob_year(year);
		
		sign.click_female_gender();
		sign.enter_username(username);
		sign.enter_password(password);
		//sign.click_signupbttn();
		
			
	}
	
	
}
