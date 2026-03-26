package com.TestNGPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class TestOrangeHRM {
	WebDriver driver;
	
	@Test
	public void testOpenWebSite() throws Exception
	{
		 driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		 Thread.sleep(3000);
	}
	
	
	@Test
	public void testEnterLoginDetails()  throws Exception
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(3));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='username']")));
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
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
	public void testQuitDriver()  throws Exception
	{
		Thread.sleep(3000);
		driver.quit();
	}
}
