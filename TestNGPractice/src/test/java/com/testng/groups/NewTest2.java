package com.testng.groups;

import org.testng.annotations.Test;

public class NewTest2 {
	@Test(groups = {"windows.sanity"})
	public void Test7()
	{
		System.out.println("Test 7");
	}
	@Test(groups= {"ios.smoke"})
	public void Test8()
	{
		System.out.println("Test 8");
	
	}
	@Test(groups = {"ios.sanity"})
	public void Test9()
	{
		System.out.println("Test 9");
	}

}
