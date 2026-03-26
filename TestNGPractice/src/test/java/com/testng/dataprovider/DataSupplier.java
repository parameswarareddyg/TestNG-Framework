package com.testng.dataprovider;

public class DataSupplier {
	@org.testng.annotations.DataProvider
	public String[] Dp1()
	{
		return new String[] {"Paramesh","Johnson","Reddy"};
	}
}
