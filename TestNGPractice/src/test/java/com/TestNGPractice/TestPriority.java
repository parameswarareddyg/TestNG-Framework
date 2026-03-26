package com.TestNGPractice;

import org.testng.annotations.Test;


public class TestPriority {
	@Test(priority = 1)
	public void signUp()
	{
		System.out.println("Signup Succesfully");
	}
	
	@Test(priority = 2)
	public void login()
	{
		System.out.println("Login Succesfully");
	}
	
	@Test(priority = 3)
	public void searchForTheFlight()
	{
		System.out.println("Search for the Flight Succesfully");
	}
	
	@Test(priority = 4)
	public void bookFlight()
	{
		System.out.println("Book Flight Succesfully");
	}
	
	@Test(priority = 5)
	public void saveTicket()
	{
		System.out.println("Save Ticket Succesfully");
	}
	
	@Test
	public void logout()
	{
		System.out.println("Logout Succesfully");
	}
	
	
	
}
