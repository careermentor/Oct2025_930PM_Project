package org.wipro.automation.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.wipro.automation.saucedemo.utilities.ReadAllProp;

public class SignupPage
{
	WebDriver driver;
	
	public SignupPage(WebDriver driver)
	{
		this.driver=driver;
		
	}
	
	
	public void click_createnewaccountbttn() throws Exception
	{
		driver.findElement(By.xpath(ReadAllProp.readelement("login_create_new_account_xpath"))).click();
		
	}
	
	
	public void enter_firstname(String fname) throws Exception
	{
		driver.findElement(By.name(ReadAllProp.readelement("signup_firstname_name"))).sendKeys(fname);
		
		
	}
	
	
	public void enter_lastname(String lname) throws Exception
	{
		driver.findElement(By.name(ReadAllProp.readelement("signup_lastname_name"))).sendKeys(lname);
		
		
	}
	
	
	public void select_dob_day(String day) throws Exception
	{
		Select dob_day = new Select(driver.findElement(By.name(ReadAllProp.readelement("signup_dob_day_name"))));
		dob_day.selectByVisibleText(day);
		
	}
	
	public void select_dob_month(String month) throws Exception
	{
		Select dob_month = new Select(driver.findElement(By.name(ReadAllProp.readelement("signup_dob_month_name"))));
		dob_month.selectByVisibleText(month);
		
	}
	
	public void select_dob_year(String year) throws Exception
	{
		Select dob_year = new Select(driver.findElement(By.name(ReadAllProp.readelement("signup_dob_year_name"))));
		dob_year.selectByVisibleText(year);
		
	}
	
	public void click_female_gender() throws Exception
	{
		driver.findElement(By.xpath(ReadAllProp.readelement("signup_gender_female_xpath"))).click();
		
	}
	
	public void enter_username(String uname) throws Exception
	{
		WebElement username = driver.findElement(By.name(ReadAllProp.readelement("signup_username_name")));
		username.sendKeys(uname);
		
	}
	
	public void enter_password(String pass) throws Exception
	{
		driver.findElement(By.name(ReadAllProp.readelement("signup_password_name"))).sendKeys(pass);
		
	}
	
	public void click_signupbttn() throws Exception
	{
		driver.findElement(By.name(ReadAllProp.readelement("signup_SignUp_button_name"))).click();
		
	}
}
