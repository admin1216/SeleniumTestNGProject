package utilities;

import java.sql.Connection;
import java.sql.DriverManager;

//used for java connect to MySQL database

public class DBUtility 
{
	
	public static Connection connectDB()
	{
	Connection con=null;

	try
	{

	Class.forName("com.mysql.cj.jdbc.Driver");

	con=DriverManager.getConnection("jdbc:mysql://localhost:3306/orangehrm","root",
	"nilamkale.2108");

	}
	catch(Exception e)
	{
	e.printStackTrace();
	}

	return con;
	}
	
/*public static Connection getConnection() throws Exception
	{

        return DriverManager.getConnection("jdbc:mysql://localhost:3306/classicmodels",
                "root",
                "nilamkale.2108");
    }*/


}
