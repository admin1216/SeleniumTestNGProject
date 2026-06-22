package tests;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import utilities.DBUtility;

public class TestDB
{
	public static void getData()
	{
	try
	{
	Connection con=DBUtility.connectDB();

	Statement stmt=con.createStatement();

	ResultSet rs=stmt.executeQuery("SELECT * FROM login_data");

	while(rs.next())
	{
	System.out.println(rs.getString("username"));

	System.out.println(rs.getString("password"));
	}
	}
	catch(Exception e)
	{
	e.printStackTrace();
	}
	}

}
