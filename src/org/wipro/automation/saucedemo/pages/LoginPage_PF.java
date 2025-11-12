package org.wipro.automation.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.wipro.automation.saucedemo.utilities.ReadAllProp;

public class LoginPage_PF
{
	WebDriver driver;
	
	public LoginPage_PF(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="user-name")
	WebElement login_username;
	
	@FindBy(name="password")
	WebElement login_password;
	
	@FindBy(css="[type='submit']")
	WebElement loginBttn;

	public void enter_username(String uname) throws Exception
	{
		//WebElement username = driver.findElement(By.id(ReadAllProp.readelement("login_username_id")))
		login_username.sendKeys(uname);
		
	}
	
	public void enter_password(String pass) throws Exception
	{
		login_password.sendKeys(pass);
		
	}
	
	public void click_loginbttn() throws Exception
	{
		//driver.findElement(By.cssSelector(ReadAllProp.readelement("login_loginbttn_css"))).click();
		loginBttn.click();
	}
}
