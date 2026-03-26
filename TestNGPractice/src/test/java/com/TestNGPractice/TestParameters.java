package com.TestNGPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import junit.framework.Assert;

public class TestParameters {
	WebDriver driver;
	
	@BeforeTest
	@Parameters("browserType")
	@Test
	public void initializeBrowser(@Optional("edge")String browserType)
	{
		switch(browserType.toLowerCase())
		{
			case "chrome"  : driver = new ChromeDriver();
							 break;
			case "firefox" : driver = new FirefoxDriver();
							 break;
			case "edge"    : driver = new EdgeDriver();
							 break;
			case "internetexplorer" : driver = new InternetExplorerDriver();
										break;
			default:System.err.println("Invalid Broswer Entered");
		}
	}

	@Parameters("url")
	@Test
	public void testOpenWebSite(String url) throws Exception
	{
		 
		 driver.manage().window().maximize();
		 driver.get(url);
		 Thread.sleep(3000);
	}
	
	
	@Parameters({"userName","password"})
	@Test
	public void testEnterLoginDetails(String userName,String password)  throws Exception
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(3));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='username']")));
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys(userName);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(password);
		Thread.sleep(3000);
	}
	
	@Test
	public void testLoginButton()  throws Exception
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(3));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type='submit']")));
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
	}
	
	@Test
	public void testMyInfo()  throws Exception
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(3));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='oxd-sidepanel-body']/descendant::span[text()='My Info']")));
		driver.findElement(By.xpath("//div[@class='oxd-sidepanel-body']/descendant::span[text()='My Info']")).click();
		Thread.sleep(3000);
	}
	
	@Test
	public void verifyMyInfo()
	{
		boolean actualValue = driver.findElement(By.xpath("//h6[.='Personal Details']")).isDisplayed();
		Assert.assertTrue(actualValue);
	}
	@AfterTest
	@Test
	public void tearsDown()  throws Exception
	{
		Thread.sleep(3000);
		driver.quit();
	}
}
