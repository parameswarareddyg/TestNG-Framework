package com.testng.dependency;


import org.testng.annotations.Test;

public class TestDependencies {
	static String trackingNumber = null;
	
	 
	@Test(priority =2 )
	public void createShipment() throws Exception
	{
		//System.out.println(5/0);
		trackingNumber = "ABC1234";
		System.out.println("Shipment Created");
	}
	
	@Test(priority =1,dependsOnMethods = {"createShipment"},alwaysRun = true)
	public void trackShipment() throws Exception
	{
		if(trackingNumber != null)
			System.out.println("Track Shipment");
		else
			throw new Exception("Invalid Tracking Number");
	}
	@Test(priority = 3,dependsOnMethods = {"createShipment","trackShipment"}, ignoreMissingDependencies = true)
	public void cancelShipment() throws Exception
	{
		if(trackingNumber != null)
			System.out.println("Cancel Shipment");
		else
			throw new Exception("Invalid Tracking Number");
	}
}
