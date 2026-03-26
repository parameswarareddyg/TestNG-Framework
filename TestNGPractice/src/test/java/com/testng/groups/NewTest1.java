package com.testng.groups;

import org.testng.annotations.Test;

public class NewTest1 {
	@Test(groups= {"functional"})
	public void Test4()
	{
		System.out.println("Test 4");
	}
	@Test(groups = {"functional","sanity"})
	public void Test5()
	{
		System.out.println("Test 5");
	
	}
	@Test(groups = {"windows.smoke"})
	public void Test6()
	{
		System.out.println("Test 6");
	}
}
