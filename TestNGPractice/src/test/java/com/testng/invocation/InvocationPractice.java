package com.testng.invocation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class InvocationPractice {
	@Test(invocationCount = 4,threadPoolSize = 3,invocationTimeOut = 40000,expectedExceptions = ArithmeticException.class)
	public void test() throws Exception
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://randomuser.me/");
		driver.findElement(By.xpath("//li[@data-label='name']")).click();
		//Thread.sleep(3000);
		System.out.println("username : "+ driver.findElement(By.id("user_value")).getText());
		driver.quit();
	}
}
