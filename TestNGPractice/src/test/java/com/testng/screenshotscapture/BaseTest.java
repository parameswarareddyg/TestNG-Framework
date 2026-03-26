package com.testng.screenshotscapture;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class BaseTest {
	public static RemoteWebDriver driver;
	public static String screenshotSubfolderName;
	
	@BeforeTest
	public void onSetup(Method m) throws MalformedURLException
	{
		ChromeOptions options = new ChromeOptions();
        options.setPlatformName("Windows 11");
        options.setBrowserVersion("latest");

        Map<String,Object> sauceOptions = new HashMap<>();
        sauceOptions.put("username", "oauth-gunnampalliparamesh-1dc43");
        sauceOptions.put("accessKey", "6614c6bc-03e8-4ddf-9bab-08139fc2535a");
        sauceOptions.put("build", "selenium-build-W1C1E");
        sauceOptions.put("name", m.getName()); // TestNG method name
        options.setCapability("sauce:options", sauceOptions);

        URL url = new URL("https://ondemand.eu-central-1.saucelabs.com/wd/hub");
        driver = new RemoteWebDriver(url, options);
		driver.manage().window().maximize();
	}
	@AfterMethod
	public void screenshotCapture(ITestResult result) throws IOException
	{
		if(result.getStatus() == ITestResult.FAILURE)
		{
			captureScreenshot(result.getTestClass().getTestName()+"_"+result.getMethod().getMethodName()+".jpg");
		}
		
	}
	@AfterTest
	public void tearDown()
	{
		driver.quit();
	}
	
	public void captureScreenshot(String filename) throws IOException
	{
		if(screenshotSubfolderName == null)
		{
			LocalDateTime date= LocalDateTime.now();
			DateTimeFormatter mydateformatter= DateTimeFormatter.ofPattern("ddMMyyyyHHmmss");
			screenshotSubfolderName = mydateformatter.format(date);
		}
		TakesScreenshot screenshot =  (TakesScreenshot) driver;
		File sourceFile = screenshot.getScreenshotAs(OutputType.FILE);
		File destfile = new File("./Screenshot/"+screenshotSubfolderName+"/"+filename);
		FileUtils.copyFile(sourceFile, destfile);
		
	}
}
