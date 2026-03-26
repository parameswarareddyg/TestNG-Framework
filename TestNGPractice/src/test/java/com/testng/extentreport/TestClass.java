package com.testng.extentreport;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.annotations.Test;

public class TestClass extends BaseTest{
	
    @Test
	public void googleTest()
	{
		driver.get("https://www.google.com/");
		extentTest.info("Naviagted to URL");
		driver.findElement(By.name("q")).sendKeys("Hyr Tutorial");
		extentTest.info("Entered Text in Search Bar");
		driver.findElement(By.name("q")).submit();
		extentTest.info("Submited Text in Search Bar");
	}
	
	@Test(groups = {"smoke","sanity"})
	public void instagramLoginTest() throws Exception
	{
		driver.get("https://www.instagram.com/");
		extentTest.info("Naviagted to URL");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[contains(@class,x6s0dn4)]/descendant::input[@name='username']")).sendKeys("paramesh@123Reddy");
		extentTest.info("Entered Username");
		driver.findElement(By.xpath("//div[contains(@class,'xdj266r')]/descendant::input[@name='password']")).sendKeys("Paramesh@34353");
		extentTest.info("Entered password");
		driver.findElement(By.xpath("//div[contains(@class,xexx8yu)]/descendant::button[@type='submit']")).click();
		extentTest.info("Clicked Submit Button Successfully");
	}
	
	@Test(groups = {"smoke","sanity","regression"})
	public void facebookTest()
	{
		driver.get("https://www.facebook.com/");
		extentTest.info("Naviagted to URL");
		driver.findElement(By.id("email")).sendKeys("Paramesh",Keys.ENTER);
		extentTest.info("Entered Username");
	}
}
