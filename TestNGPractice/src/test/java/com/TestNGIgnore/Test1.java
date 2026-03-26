package com.TestNGIgnore;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;
//method level Ignore Case type @Ignore or @Test(enabled = false)
//@Ignore
public class Test1 {
	@Test
	public void method1()
	{
		System.out.println("Method1");
	}
	@Ignore
	@Test
	public void method2()
	{
		System.out.println("Method2");
	}
	@Test
	public void method3()
	{
		System.out.println("Method3");
	}
	@Test(enabled= false)
	public void method4()
	{
		System.out.println("Method4");
	}
}
