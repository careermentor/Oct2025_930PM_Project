package org.xyz.automation.project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DifferentControls 
{

	WebDriver driver;
	
	
	@BeforeMethod
	public void launchbrowser()
	{
		
		driver=new ChromeDriver();  //launch the chrome browser
		
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		
		
	}
	
	@AfterMethod
	public void closebrowser()
	{
		driver.close();
	}
	

	@Test
	public void tc01_validate_login_functionality_valid_credemtial()
	{
		
		
		
		WebElement username = driver.findElement(By.id("email"));
		username.sendKeys("standard_user");
		
		driver.findElement(By.name("pass")).sendKeys("secret_sauce");
		
		driver.findElement(By.cssSelector("[type='submit']")).click();
		
		
	}
	
	@Test
	public void tc02_validate_signup_functionality_valid_data()
	{
		
		driver.findElement(By.xpath("//a[text()='Create new account']")).click();
		
		driver.findElement(By.name("firstname")).sendKeys("John");
		driver.findElement(By.name("lastname")).sendKeys("Lee");
		
		Select dob_day = new Select(driver.findElement(By.name("birthday_day")));
		dob_day.selectByIndex(2);  //3
		//dob_day.selectByValue("2");//2
		//dob_day.selectByVisibleText("5");
		
		//dob_day.deselectAll();
		
		driver.findElement(By.xpath("//label[text()='Male']")).click();
		
		
	}
	
}
