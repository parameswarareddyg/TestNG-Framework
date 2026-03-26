package com.testng.dependency;

import org.testng.annotations.Test;

public class TestGroupDependencies {
	
	@Test(groups = "smoke")
	public void test1()
	{
		System.out.println("Smoke");
	}
	
	@Test(groups = "smoke")
	public void test2()
	{
		System.out.println("Smoke");
	}
	
	@Test(groups = "smoke")
	public void test3()
	{
		System.out.println("Smoke");
	}
	
	@Test(groups = "sanity")
	public void test4()
	{
		System.out.println("Sanity");
	}
	
	@Test(groups = "sanity")
	public void test5()
	{
		System.out.println("Sanity");
	}
	
	@Test(groups = "sanity")
	public void test6()
	{
		System.out.println("Sanity");
	}
	
	@Test(groups = "regression")
	public void test7()
	{
		System.out.println("Regression");
	}
	
	@Test(groups = "regression")
	public void test8()
	{
		System.out.println("Regression");
	}
	
	@Test(groups = "regression")
	public void test9()
	{
		System.out.println("Regression");
	}
	
	@Test(dependsOnGroups = {"smoke","sanity","regression"})
	public void test0()
	{
		System.out.println("Main Test");
	}
}
