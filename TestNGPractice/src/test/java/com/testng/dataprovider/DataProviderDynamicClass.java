package com.testng.dataprovider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class DataProviderDynamicClass {

	@Test(dataProvider  = "getData", dataProviderClass = ReadDataFromExcel.class)
	public void testOrangeHRM(String username,String password)
	{
		 WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(3));
		 wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='username']")));
		 driver.findElement(By.xpath("//input[@name='username']")).sendKeys(username);
		 driver.findElement(By.xpath("//input[@name='password']")).sendKeys(password);
		 driver.findElement(By.xpath("//button[@type='submit']")).click();
		 wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='oxd-sidepanel-body']/descendant::span[text()='My Info']")));
		 driver.findElement(By.xpath("//div[@class='oxd-sidepanel-body']/descendant::span[text()='My Info']")).click();
		 driver.quit();
		 
	}
}
