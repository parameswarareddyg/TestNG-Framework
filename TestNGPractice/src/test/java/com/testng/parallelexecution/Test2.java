package com.testng.parallelexecution;

import org.testng.annotations.Test;

public class Test2 {
	@Test
	public void method5()
	{
		System.out.println("Test2 >>> Method5 >>> "+Thread.currentThread().getId());
	}
	@Test
	public void method6()
	{
		System.out.println("Test2 >>> Method6 >>> "+Thread.currentThread().getId());
	}
	@Test
	public void method7()
	{
		System.out.println("Test2 >>> Method7 >>> "+Thread.currentThread().getId());
	}
	@Test
	public void method8()
	{
		System.out.println("Test2 >>> Method8 >>> "+Thread.currentThread().getId());
	}
}
