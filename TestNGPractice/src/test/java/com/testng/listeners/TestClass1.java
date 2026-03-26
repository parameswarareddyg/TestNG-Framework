package com.testng.listeners;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import junit.framework.Assert;
@Listeners(ITestListenersClass.class)
public class TestClass1 {
	@Test
	public void testmethod1()
	{
		 System.out.println("I am on testmethod1");
	}
	
	@Test
	public void testmethod2()
	{
		 System.out.println("I am on testmethod2");
		 Assert.assertTrue(false);
	}
	@Test(timeOut = 1000)
	public void testmethod3() throws Exception
	{
		 System.out.println("I am on testmethod3");
		 Thread.sleep(2000);
	}
	@Test(dependsOnMethods="testmethod3",alwaysRun = true)
	public void testmethod4()
	{
		 System.out.println("I am on testmethod4");
	}
	
}
