package com.testng.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
 
public class MyDataBase {

	public static void main(String[] args) {
		
		try {
			List<Integer> employeeIds = new ArrayList<>();
			Connection conn= DriverManager.getConnection("jdbc:mysql://localhost:3306/greekforgreeks", "root", "Chervik@13");
			Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery("Select * from employees");
			while(rs.next())
			{
				employeeIds.add(rs.getInt("EMP_ID"));
			}
			Random rand = new Random();
			int randomIds = employeeIds.get(rand.nextInt(employeeIds.size()));
			System.out.println(randomIds);
			conn.close();
		}catch(Exception e)
		{
			e.printStackTrace();
		}
	}

}
