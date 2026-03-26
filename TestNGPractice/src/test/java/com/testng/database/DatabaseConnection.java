package com.testng.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Random;

public class DatabaseConnection {

	public static void main(String[] args) {
		ArrayList<Integer> arrlst = new ArrayList<>();
		try {
			Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/greekforgreeks","root","Chervik@13");
			java.sql.Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery("Select * from Employees");
			while(rs.next())
			{
				arrlst.add(rs.getInt("EMP_ID"));
			}
			Random rndm = new Random();
			System.out.println(arrlst.get(rndm.nextInt(arrlst.size())));
		}catch(Exception e) {
			
		}

	}

}
