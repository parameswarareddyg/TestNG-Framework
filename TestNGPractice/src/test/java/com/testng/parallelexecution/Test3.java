package com.testng.parallelexecution;

import org.testng.annotations.Test;

public class Test3 {
	@Test
	public void method9()
	{
		System.out.println("Test3 >>> Method9 >>> "+Thread.currentThread().getId());
	}
	@Test
	public void method10()
	{
		System.out.println("Test3 >>> Method10 >>> "+Thread.currentThread().getId());
	}
	@Test
	public void method11()
	{
		System.out.println("Test3 >>> Method11 >>> "+Thread.currentThread().getId());
	}
	@Test
	public void method12()
	{
		System.out.println("Test3 >>> Method12 >>> "+Thread.currentThread().getId());
	}
}
