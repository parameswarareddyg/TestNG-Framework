package com.TestNGPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestFacebook {
	
	WebDriver driver;
	@Test
	public void navigateFacebook() throws Exception
	{
	
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		//Implicit Wait
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Explicit Wait
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
//		
//		//FluentWait
//		FluentWait<WebDriver> wait1 = new FluentWait<WebDriver>(driver)
//									 .withTimeout(Duration.ofSeconds(10))
//									 .pollingEvery(Duration.ofSeconds(2))
//									 .ignoring(NumberFormatException.class);
		
		
		//Enter Text into email input
		driver.findElement(By.id("email")).sendKeys("Paramesh",Keys.ENTER);
		Thread.sleep(3000);
		SoftAssert softAssert = new SoftAssert();
		
		//Validate Title using Soft Assertion
		String actualTitle = driver.getTitle();
		String expectedTitle = "Log in to Facebook";
		softAssert.assertEquals(actualTitle, expectedTitle,"Title Missmatched error");
		
		//validate URL
		String actualURL = driver.getCurrentUrl();
		String expectedURL = "https://www.facebook.com/";
		softAssert.assertNotEquals(actualURL,expectedURL,"Title Missmatch Error");
		
		//validate Text
		String actualText = driver.findElement(By.id("email")).getAttribute("value");
		String expectedText = "";
		softAssert.assertEquals(actualText,expectedText,"Email Text Missmatched error");
		
		//Validate Error Message
		String actualMessage = driver.findElement(By.xpath("(//div[@id='email_container']/div)[last()]")).getText();
		String expectedMessage = "The email address you entered isn't connected to an account. Find your account and log in.";
		softAssert.assertEquals(actualMessage, expectedMessage,"Error Message Missmatched");
		
		//Validate Border
		String actualBorder = driver.findElement(By.id("email")).getCssValue("border");
		String expectedBorder = "1px solid rgb(240, 40, 73)";
		softAssert.assertEquals(actualBorder,expectedBorder,"Border Missmatched Error");
		
		driver.quit();
		softAssert.assertAll();
		
		
		
		
	}

}
