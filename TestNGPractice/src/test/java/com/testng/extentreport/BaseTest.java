package com.testng.extentreport;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class BaseTest {
	
	public static WebDriver driver;
	public static String screenshotSubfolderName;
	public static ExtentReports extentReport;
	public static ExtentTest extentTest;
	
	@BeforeSuite
	public void initiallizeReport() 
	{
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter("AllTest.html");
		extentReport = new ExtentReports();
		extentReport.attachReporter(sparkReporter);
		extentReport.setSystemInfo("OS ", System.getProperty("os.name"));
		extentReport.setSystemInfo("Java ", System.getProperty("java.version"));
	}
	@Parameters("browserType")
	@BeforeTest
	public void onSetup(@Optional("chrome") String type,ITestContext context)
	{
		switch(type)
		{
			case "chrome": driver = new ChromeDriver();
							break;
			case "firefox":driver = new FirefoxDriver();
							break;
			case "edge" : driver = new EdgeDriver();
							break;
			default:System.err.println("Browser is not correctly chossed");
		}
		
		driver.manage().window().maximize();
		extentTest = extentReport.createTest(context.getName());
		Capabilities capabilities = ((RemoteWebDriver) driver).getCapabilities();
//		String browser = capabilities.getBrowserName()+" "+capabilities.getBrowserVersion();
        String author = context.getCurrentXmlTest().getParameter("author");
//		
		extentTest.assignAuthor(author);
        extentTest.assignDevice(capabilities.getBrowserName()+" "+capabilities.getBrowserVersion());
		
	}

	@AfterMethod
	public void screenshotCapture(ITestResult result,Method m) throws IOException
	{
		if(result.getStatus() == ITestResult.FAILURE)
		{
			String ScreenshotPath = null;
			ScreenshotPath =  captureScreenshot(result.getTestClass().getTestName()+"_"+result.getMethod().getMethodName()+".jpg");
			extentTest.addScreenCaptureFromPath(ScreenshotPath,m.getName()+" test is failed");
			extentTest.fail(result.getThrowable());
		}
		else if(result.getStatus() == ITestResult.SUCCESS)
		{
			extentTest.pass(m.getName()+" test is passed");
		}
		
		extentTest.assignCategory(m.getAnnotation(org.testng.annotations.Test.class).groups());

	}
	
	@AfterTest
	public void tearDown()
	{
		driver.quit();
	}
	
	@AfterSuite
	public void generateTestReport() throws Exception
	{
		extentReport.flush();
		Desktop.getDesktop().browse(new File("AllTest.html").toURI());
	}
	
	public static String captureScreenshot()
	{
		TakesScreenshot screenshot = (TakesScreenshot)driver;
		String base64 = screenshot.getScreenshotAs(OutputType.BASE64);
		System.out.println("Screenshot Captured Succesfully");
		return base64;
	}
	
	public static String captureScreenshot(String filename)
	{
		TakesScreenshot screenshot = (TakesScreenshot) driver;
		File srcFile = screenshot.getScreenshotAs(OutputType.FILE);
		File destFile = new File("./screenshots"+filename);
		try {
			FileUtils.copyFile(srcFile, destFile);
			System.out.println("Screenshot Captured Succesfully");
		}
		catch(Exception e)
		{
			System.err.println(e);
		}
		
		return destFile.getAbsolutePath();
	}
	
}
