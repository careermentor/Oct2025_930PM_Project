package org.xyz.automation.project;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.collections4.bag.SynchronizedSortedBag;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class FirstAutomation 
{

	@Test
	public void tc01_validate_login_functionality_valid_credemtial() throws Exception
	{
		
		//WebDriver driver =new ChromeDriver();  //launch the chrome browser
		WebDriver driver =new EdgeDriver();  //launch the edge browser
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		
		WebElement username = driver.findElement(By.id("user-name"));
		username.sendKeys("standard_user");
		
		//username.clear();
		
		//username.sendKeys("normal_user");
		
		driver.findElement(By.name("password")).sendKeys("secret_sauce1234");
		
		driver.findElement(By.cssSelector("[value='Login']")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		
		wait.until(ExpectedConditions.textToBePresentInElement(driver.findElement(By.cssSelector("[data-test='error']")), "Epic sadface: Username and password do not match any user in this service"));
		
		
		if(driver.findElement(By.cssSelector("[data-test='error']")).isDisplayed())  //error message displayed
		{
			
			System.out.println(driver.findElement(By.cssSelector("[data-test='error']")).getText());
		}
		
		/*
		List<WebElement> list_of_products = driver.findElements(By.xpath("//div[@class='inventory_item_name ']"));
		[data-test='error']
		if(list_of_products.size()>0)
		{
			list_of_products.get(0).click();
		}
		
		
		String data1 = "Java";
		Object[] data2 = {"user1, pass1","dob, fn"};  //1-D
		Object[][] data3 = {{"user1, pass1","dob, fn"}, {"user2, pass2","dob1, fn1"}, {"user1, pass1","dob, fn"}};
		
		System.out.println(data3);
		
		List<String> lang = new ArrayList<>();
		lang.add("Java");
		lang.add("Python");
		lang.add("JavaScript");
		
		System.out.println(lang);
		*/
		
		
		
		//driver.close();
	}
	
}
