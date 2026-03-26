package com.testng.parallelexecution;

import org.testng.annotations.Test;

public class Test4 {
	@Test
	public void method13()
	{
		System.out.println("Test4 >>> Method13 >>> "+Thread.currentThread().getId());
	}
	@Test
	public void method14()
	{
		System.out.println("Test4 >>> Method14 >>> "+Thread.currentThread().getId());
	}
}
