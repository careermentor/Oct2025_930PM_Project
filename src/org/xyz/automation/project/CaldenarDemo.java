package org.xyz.automation.project;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class CaldenarDemo 
{

	@Test(enabled=false)
	public void iconbased_calendar() throws Exception
	{
		
		
		WebDriver driver =new ChromeDriver();  
		
		driver.manage().window().maximize();
		
		driver.get("https://www.makemytrip.com/");
		
		Thread.sleep(5000);
		
		driver.findElement(By.cssSelector("[data-cy='closeModal']")).click();
		
		driver.findElement(By.cssSelector("[data-cy='departureDate']")).click();
		
		Thread.sleep(5000);
		
		driver.findElement(By.cssSelector("[aria-label='Wed Nov 12 2025']")).click();
	}
	
	@Test(enabled=true)
	public void textbased_calendar() throws Exception
	{
		
		
		WebDriver driver =new ChromeDriver();  
		
		driver.manage().window().maximize();
		
		driver.get("https://practice-automation.com/calendars/");
		
		driver.findElement(By.xpath("//input[contains(@id,'selectorenteradate')]")).sendKeys("2020-05-10");
		
		//Actions act = new Actions(driver);
		//act.sendKeys(Keys.PAGE_DOWN).perform();
		
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//button[text()='10']")).click();
		
		
	}
	
}
