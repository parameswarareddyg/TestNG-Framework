package com.testng.screenshotscapture;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ITestListenerClass extends BaseTest implements ITestListener{

	

	@Override
	public void onTestFailure(ITestResult result) {
		try {
			captureScreenshot(result.getTestClass().getTestName()+"_"+result.getMethod().getMethodName()+".jpg");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	
}
