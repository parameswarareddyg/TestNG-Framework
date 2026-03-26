package com.testng.dataprovider;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.testng.annotations.Test;

public class ParametersOfTestMethod {
	@Test(dataProvider = "Dp1")
	public void testMethod1(String value)
	{
		System.out.println(value);
	}
	@Test(dataProvider = "Dp2")
	public void testMethod2(String value,String value1)
	{
		System.out.println(value);
		System.out.println(value1);
	}
	@Test(dataProvider = "Dp2")
	public void testMethod3(String [] value)
	{
		System.out.println(value[0]+ " >>> "+value[1]);
	
	}
	
	@Test(dataProvider = "Dp3")
	public void testMethod4(Object value)
	{
		System.out.println(value);
	}

	
	@Test(dataProvider = "Dp4")
	public void testMethod5(Object [] value)
	{
		System.out.println(value[0]+ " >>> "+value[1]);
	}
	
	
	@Test(dataProvider = "Dp5")
	public void testMethod6(Object value)
	{
		System.out.println(value);
	}
	
	@Test(dataProvider = "Dp6")
	public void testMethod7(Object[] value)
	{
		System.out.println(value[0]+">>>>"+value[1]);
	}
	
	@Test(dataProvider = "Dp7")
	public void testMethod8(Object[][] value)
	{
		System.out.println(value[0][0]+"------------"+value[0][1]);
		System.out.println(value[1][0]+"------------"+value[1][1]);
	}
	
	
	//////////////////////////////////////////
	@org.testng.annotations.DataProvider()
	public String[] Dp1()
	{
		String[] data = new String[] {"Paramesh","Reddy"};
		return data;
	}
	
	@org.testng.annotations.DataProvider()
	public String[][] Dp2()
	{
		String [][] data1 = new String[][]{
			{"Paramesh","Reddy"},
			{"Johnson","Baby"}
		};
		return data1;
	}
	@org.testng.annotations.DataProvider()
	public Object[] Dp3()
	{
		Object[] data = new Object[] {"Paramesh","Reddy"};
		return data;
	}
	
	@org.testng.annotations.DataProvider()
	public Object[][] Dp4()
	{
		Object [][] data1 = new Object[][]{
			{"Paramesh","Reddy"},
			{"Johnson","Baby"}
		};
		return data1;
	}
	
	@org.testng.annotations.DataProvider
	public Iterator<Object> Dp5()
	{
		List<Object> data = new ArrayList<>();
		data.add("Paramesh");
		data.add("Reddy");
		
		return data.iterator();
		
	}
	
	@org.testng.annotations.DataProvider
	public Iterator<Object[]> Dp6()
	{
		List<Object[]> data = new ArrayList<>();
		data.add(new Object[] {"Paramesh","Reddy"});
		data.add(new Object[] {"Johnson","Baby"});
		
		return data.iterator();
		
	}
	
	@org.testng.annotations.DataProvider
	public Iterator<Object[][]> Dp7()
	{
		List<Object[][]> data = new ArrayList<>();
		data.add(new Object[][] {{"Paramesh","Reddy"},{"Gunnampalli","Reddy"}});
		data.add(new Object[][]{ {"Johnson","Baby"},{"John","Son"}});
		
		return data.iterator();
		
	}
}
