package org.wipro.automation.saucedemo.testdata;

import org.testng.annotations.DataProvider;

public class DataGenerator 
{

	@DataProvider(name="login")
	public Object[][] login_data()
	{
		//String data1 = "user1";
		//Object[] data2 = {"user1", "pass1"};  //1-d array
		Object[][] data3 = {{"user1", "pass1"},{"user2", "pass2"},{"user3", "pass3"}};  //2-d array
		return data3;
		
	}
	
	
	@DataProvider(name="signup")
	public Object[][] signup_data()
	{
		//String data1 = "user1";
		//Object[] data2 = {"user1", "pass1"};  //1-d array
		Object[][] data3 = {{"John", "Lee", "2000", "user1", "pass1"},{"David", "Seo", "2021", "user2", "pass2"}};
		return data3;
		
	}
	
}
