package com.testng.dataprovider;

import org.testng.annotations.Test;

public class DataProviderIndices {
	@Test(dataProvider = "dp1")
	public void testMethod(String val)
	{
		System.out.println(val);
	}
	
	@org.testng.annotations.DataProvider(indices = {0,3})
	public String[] dp1()
	{
		String [] data = {"Alice","Bob","Charlie","Dany"};
		return data;
	}
}
