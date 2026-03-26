package com.testng.dataprovider;

import org.testng.annotations.Test;

public class DataProviderSeperator {
	@Test(dataProvider = "Dp1", dataProviderClass = DataSupplier.class)
	public void TestMethod(String value)
	{
		System.out.println(value);
	}
}
