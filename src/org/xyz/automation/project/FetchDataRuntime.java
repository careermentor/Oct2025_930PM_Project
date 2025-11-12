package org.xyz.automation.project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FetchDataRuntime 
{

	@Test
	public void tc01_validate_login_functionality_valid_credemtial() throws Exception
	{
		
		WebDriver driver =new ChromeDriver();  //launch the edge browser
		
		driver.manage().window().maximize();
		
		String expURL = "https://www.facebook.com/";
	
		
		driver.get(expURL);  //action
		
		String actURL = driver.getCurrentUrl(); //fetch URL
	
		Assert.assertEquals(actURL, expURL);
		
		String expLoginTitle = "Facebook – log in or sign up";
		
		String actLoginTitle = driver.getTitle();  //fetch page title
		
		Assert.assertEquals(actLoginTitle, expLoginTitle);
		
		String exp_username = "Email address or phone number";
		String act_username = driver.findElement(By.id("email")).getAttribute("placeholder");  //fetch attribute value
		System.out.println(act_username);
		
		Assert.assertEquals(act_username, exp_username);
		
		
		String exp_Login = "Log in";
		String act_Login = driver.findElement(By.name("login")).getText();  //fetch link text
		
		Assert.assertEquals(act_Login, exp_Login);
		
		//System.out.println(driver.findElement(By.name("login")).getLocation());
		
		//System.out.println(driver.getPageSource());
		
	}
	
}
