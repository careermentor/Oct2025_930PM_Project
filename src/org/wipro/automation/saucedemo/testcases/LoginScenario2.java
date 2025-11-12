package org.wipro.automation.saucedemo.testcases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import org.wipro.automation.saucedemo.base.InitiateBrowser;
import org.wipro.automation.saucedemo.pages.LoginPage;

public class LoginScenario2 extends InitiateBrowser
{
	//WebDriver driver; (parent class)

	@Test
	public void validate_valid_login_Crentail() throws Exception
	{
		
		LoginPage login = new LoginPage(driver);
		login.enter_username("user1");
		login.enter_password("pass1234");
		login.click_loginbttn();
		
		//"this.driver" is null
	}
	
	
}
