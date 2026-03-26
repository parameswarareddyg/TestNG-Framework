package com.TestNGIgnore;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;
//Ignore class level using @ignore on top of class
@Ignore
public class Test2 {
	@Test
	public void method5()
	{
		System.out.println("Method5");
	}
	@Test
	public void method6()
	{
		System.out.println("Method6");
	}
	@Test
	public void method7()
	{
		System.out.println("Method7");
	}
	@Test
	public void method8()
	{
		System.out.println("Method8");
	}
}
