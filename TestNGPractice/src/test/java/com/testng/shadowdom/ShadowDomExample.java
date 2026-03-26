package com.testng.shadowdom;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ShadowDomExample {
	@Test
	public void shadowDOMTest()
	{
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		WebElement usernameElement = (WebElement)js.executeScript("return document.querySelector('div#userName').shadowRoot.querySelector('input#kils')");
		WebElement pizzaInputElement = (WebElement)js.executeScript("return document.querySelector('div#userName').shadowRoot.querySelector('div#app2').shadowRoot.querySelector('input#pizza')");
		js.executeScript("arguments[0].scrollIntoView(true)",usernameElement);
		js.executeScript("arguments[0].value='username';", usernameElement);
		js.executeScript("arguments[0].value='Dominos';", pizzaInputElement);
		
		
		try {
			Thread.sleep(6000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.quit();
	}
}
