package org.xyz.automation.project;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.commons.collections4.bag.SynchronizedSortedBag;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class HandleKBMouseWindows 
{

	Actions act;
	
	
	@Test
	public void handleFrames() throws Exception
	{
		
		//WebDriver driver =new ChromeDriver();  //launch the chrome browser
		WebDriver driver =new EdgeDriver();  //launch the edge browser
		driver.get("https://demoqa.com/frames");
		driver.manage().window().maximize();
		
		System.out.println(driver.findElement(By.xpath("//h1[text()='Frames']")).getText());
		
		driver.switchTo().frame("frame1");
		
		System.out.println(driver.findElement(By.xpath("//h1[text()='This is a sample page']")).getText());
		
		CaptureScreenshot.testresults(driver,"handleFrames");
	
	}
	
	@Test(enabled=true)
	public void handleAlerts() throws Exception
	{
		
		//WebDriver driver =new ChromeDriver();  //launch the chrome browser
		WebDriver driver =new EdgeDriver();  //launch the edge browser
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.manage().window().maximize();
		
		driver.findElement(By.className("signin-btn")).click();
		
		Thread.sleep(5000);
		
		driver.switchTo().alert().accept();
		CaptureScreenshot.testresults(driver,"handleAlerts");
	}
	
	@Test(enabled=false)
	public void handleMouse() throws Exception
	{
		
		//WebDriver driver =new ChromeDriver();  //launch the chrome browser
		WebDriver driver =new EdgeDriver();  //launch the edge browser
		driver.get("https://www.mphasis.com/home.html");
		driver.manage().window().maximize();
		
		act = new Actions(driver);
		
		//act.click(driver.findElement(By.xpath("//a[text()='Our Approach']"))).perform();
		//act.doubleClick(driver.findElement(By.xpath("//a[text()='Our Approach']"))).perform();
		//act.contextClick(driver.findElement(By.xpath("//a[text()='Our Approach']"))).perform();  //right click
		
		
		act.moveToElement(driver.findElement(By.xpath("//a[text()='Industries']"))).perform();
		
		//act.click(driver.findElement(By.xpath("//span[text()=' HealthCare ']"))).perform();
		
		act.keyDown(Keys.CONTROL).click(driver.findElement(By.xpath("//span[text()=' HealthCare ']"))).keyUp(Keys.CONTROL).perform();
		
		Set<String> windowsid = driver.getWindowHandles();
		
		System.out.println(windowsid);
		
		Iterator<String> itr = windowsid.iterator();
		
		String win1 = itr.next();
		String win2 = itr.next();
		
		driver.switchTo().window(win2);
		//driver.switchTo().window(win1);
		
		
		/*
		WebElement src = driver.findElement(By.xpath(""));
		
		WebElement tgt = driver.findElement(By.xpath(""));
		
		act.dragAndDrop(src, tgt).perform();
		*/
		
	}
	
	@Test(enabled=false)
	public void handleKeyboard() throws Exception
	{
		
		//WebDriver driver =new ChromeDriver();  //launch the chrome browser
		WebDriver driver =new EdgeDriver();  //launch the edge browser
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		act = new Actions(driver);
		
		act.sendKeys("user1").perform();
		
		Thread.sleep(5000);
		
		act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.BACK_SPACE).perform();
		
	//	act.sendKeys(Keys.TAB).perform();
	//	act.sendKeys("pass1").perform();
	//	act.sendKeys(Keys.ENTER).perform();
		
	}
	
}
