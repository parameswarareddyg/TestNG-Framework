package com.testng.screenshotscapture;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.annotations.Test;

public class TestClass extends BaseTest{
	
	@Test
	public void googleTest()
	{
		driver.get("https://www.google.com/");
		driver.findElement(By.name("q")).sendKeys("Hyr Tutorial");
		driver.findElement(By.name("q")).submit();
	}
	
	@Test
	public void instagramLoginTest() throws Exception
	{
		driver.get("https://www.instagram.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[contains(@class,x6s0dn4)]/descendant::input[@name='username']")).sendKeys("paramesh@123Reddy");
		driver.findElement(By.xpath("//div[contains(@class,'xdj266r')]/descendant::input[@name='password']")).sendKeys("Paramesh@34353");
		driver.findElement(By.xpath("//div[contains(@class,xexx8yu)]/descendant::button[@type='submit']")).click();
	}
	
	@Test
	public void facebookTest()
	{
		driver.get("https://www.facebook.com/");
		driver.findElement(By.id("email")).sendKeys("Paramesh",Keys.ENTER);
	}
}
