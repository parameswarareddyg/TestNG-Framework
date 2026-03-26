package com.testng.groups;

import org.testng.annotations.Test;

public class NewTest {
	@Test(groups = {"smoke"})
	public void Test1()
	{
		System.out.println("Test 1");
	}
	@Test(groups = {"smoke","sanity"})
	public void Test2()
	{
		System.out.println("Test 2");
	
	}
	@Test
	public void Test3()
	{
		System.out.println("Test 3");
	}
}
