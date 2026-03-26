package com.testng.fluentwait;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class FluentWait {

	@Test
	public void fluentWaitTest()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		//implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
		
		//Explicit Wait
		new WebDriverWait(driver, Duration.ofSeconds(8)).until(ExpectedConditions.visibilityOfElementLocated(By.xpath(null)));
		
		org.openqa.selenium.support.ui.FluentWait<WebDriver> wait = new org.openqa.selenium.support.ui.FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(10))
				.pollingEvery(Duration.ofSeconds(2))
				.ignoring(NoSuchElementException.class);
		
		WebElement element = wait.until(new Function<WebDriver,WebElement>()		{
			public WebElement apply(WebDriver driver)
			{
				return driver.findElement(By.xpath("//textarea[@name='q']"));
			}
			
		});
		element.sendKeys("Hyr tutorials");
		driver.quit();
		
	}
}
