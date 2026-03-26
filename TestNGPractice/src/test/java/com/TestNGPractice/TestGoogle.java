package com.TestNGPractice;

import static org.testng.Assert.assertEquals;

import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

public class TestGoogle {
    WebDriver driver;

    @BeforeMethod
    public void setup(Method m) {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
//		ChromeOptions options = new ChromeOptions();
//		options.setPlatformName("Windows 11");
//		options.setBrowserVersion("latest");
//		Map<String,Object> sauceOptions = new HashMap<>();
//		sauceOptions.put("username", "oauth-gunnampalliparamesh-1dc43");
//		sauceOptions.put("accesskey","6614c6bc-03e8-4ddf-9bab-08139fc2535a");
//		sauceOptions.put("build", "selenium-build-W1C1E");
//		sauceOptions.put("name", m.getName());
//		options.setCapability("sauce:options", sauceOptions);
//		URL url = new URL("https://ondemand.eu-central-1.saucelabs.com:443/wd/hub");
//		
//		RemoteWebDriver driver1 = new RemoteWebDriver(url, options);
    }

    @AfterMethod
    public void tearDown() throws Exception {
        Thread.sleep(3000);
        driver.quit();
    }

    @Test 
    public void sendKeysInGoogle() throws Exception {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.google.com/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("q")));
        driver.findElement(By.name("q")).sendKeys("hyr tutorials", Keys.ENTER);
        Thread.sleep(3000);
        System.out.println(driver.getTitle());
    }

    @Test
    public void updateCredentials() throws Exception {
        driver.get("https://www.instagram.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='username']")));
        driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("password");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        System.out.println(driver.getTitle());
    }

    @Test
    public void validateTitle() throws Exception {
        driver.get("https://www.google.com/");
        String expectedTitle = "Googles";
        String actualTitle = driver.getTitle();
        assertEquals(actualTitle, expectedTitle, "Title Mismatch Error");
    }
}
