package com.testng.saucelabs;

import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class GoogleClass {

    //private RemoteWebDriver driver;
    private WebDriver driver;

    @Test
    public void googleTest(Method method) throws MalformedURLException {
		/*//Remote Driver code setup
		 * ChromeOptions options = new ChromeOptions();
		 * options.addArguments("--lang=en"); options.setPlatformName("Windows 11");
		 * options.setBrowserVersion("latest");
		 * 
		 * Map<String,Object> sauceOptions = new HashMap<>();
		 * sauceOptions.put("username", "oauth-gunnampalliparamesh-1dc43");
		 * sauceOptions.put("accessKey", "6614c6bc-03e8-4ddf-9bab-08139fc2535a");
		 * sauceOptions.put("build", "selenium-build-W1C1E"); sauceOptions.put("name",
		 * method.getName());
		 * 
		 * options.setCapability("sauce:options", sauceOptions);
		 * 
		 * URL url = new URL("https://ondemand.eu-central-1.saucelabs.com/wd/hub");
		 * driver = new RemoteWebDriver(url, options);
		 */
    	
    	String downloadFilePath = "D:\\browserdownloads";
    	Map<String,Object> prefs = new HashMap<>();
    	prefs.put("download.default_directory", downloadFilePath);
    	prefs.put("download.prompt_for_download", false);
    	prefs.put("download.directory_upgrade", true);
    	prefs.put("safebrowsing.enabled", true);
    	ChromeOptions options = new ChromeOptions();
    	options.setExperimentalOption("prefs", prefs);
    	driver = new ChromeDriver(options);
    	driver.manage().window().maximize();
        driver.get("https://www.whatsapp.com/download");
        WebElement downloadLink = driver.findElement(By.xpath("//a[.//span[normalize-space()='Download']]"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", downloadLink);
        try {
			Thread.sleep(50000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//
//        // Step 1: Handle Google consent popup (multi-language support)
//        try {
//            WebElement acceptButton = wait.until(ExpectedConditions.elementToBeClickable(
//                By.xpath("//button[normalize-space()='Zaakceptuj wszystko' or normalize-space()='Accept all' or normalize-space()='I agree']")
//            ));
//            acceptButton.click();
//            System.out.println("Consent popup dismissed.");
//        } catch (Exception e) {
//            System.out.println("Consent popup not found or already dismissed.");
//        }

        // Step 2: Wait for the visible search box
//        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
//            By.cssSelector("textarea[name='q']")
//        ));
//        searchBox.clear();
//        searchBox.sendKeys("Hyr Tutorial");
//        searchBox.submit();
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (driver != null) {
            //driver.executeScript("sauce:job-result=" + (result.isSuccess() ? "passed" : "failed"));
            driver.quit();
        }
    }
}
