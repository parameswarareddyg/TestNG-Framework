package com.testng.dependency;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class TestDependency {

	/*
	 * @Ignore
	 */
	@Test public void test1() {
		System.out.println("Test 1"); 
	}

	@Test(dependsOnMethods = "test1")
	public void test2()
	{
		System.out.println("Test 2");
	}

}
