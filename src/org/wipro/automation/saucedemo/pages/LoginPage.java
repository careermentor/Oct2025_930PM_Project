package org.wipro.automation.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.wipro.automation.saucedemo.utilities.ReadAllProp;

public class LoginPage
{
	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		
	}
	
		public void enter_username(String uname) throws Exception
	{
		WebElement username = driver.findElement(By.id(ReadAllProp.readelement("login_username_id")));
		username.sendKeys(uname);
		
	}
	
	public void enter_password(String pass) throws Exception
	{
		driver.findElement(By.name(ReadAllProp.readelement("login_password_name"))).sendKeys(pass);
		
	}
	
	public void click_loginbttn() throws Exception
	{
		driver.findElement(By.cssSelector(ReadAllProp.readelement("login_loginbttn_css"))).click();
		
	}
}
