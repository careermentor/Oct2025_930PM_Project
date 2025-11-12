package org.wipro.automation.saucedemo.testcases;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.wipro.automation.saucedemo.base.InitiateBrowser;
import org.wipro.automation.saucedemo.pages.LoginPage;
import org.wipro.automation.saucedemo.testdata.DataGenerator;

public class LoginScenario_DDF extends InitiateBrowser
{
	//WebDriver driver; (parent class)

	@Test(dataProvider="login", dataProviderClass=DataGenerator.class)
	public void validate_valid_login_Crentail(String username, String password) throws Exception
	{
		
		LoginPage login = new LoginPage(driver);
		login.enter_username(username);
		login.enter_password(password);
		login.click_loginbttn();
		
	
	}
	
	
	
}
