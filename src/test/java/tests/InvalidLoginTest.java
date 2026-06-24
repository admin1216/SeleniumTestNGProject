package tests;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.testng.Assert;
import org.testng.annotations.Test;



import BaseClass.baseclass;
import pages.LoginPage;
import utilities.DBUtility;



	public class InvalidLoginTest extends baseclass 
	{
		 @Test(groups = {"regression"})
       public void verifyInvalidLogin() throws SQLException
          {

        	  
        	  Connection con = DBUtility.connectDB();

    		  Statement stmt = con.createStatement();

    		  ResultSet rs = stmt.executeQuery(
    		          "SELECT username,password FROM login_data WHERE id=2");

    		  if(rs.next())
    		  {
    		      String username = rs.getString("username");
    		      String password = rs.getString("password");
        	  
        	  
        	  
	        LoginPage login =new LoginPage(driver);

	       /* login.enterUsername("Admin");
             login.enterPassword("wrong123");*/
            
	        login.enterUsername(username);
            login.enterPassword(password);
	         
	        login.clickLogin();

	        String actual =login.getErrorMessage();

	        String expected ="Invalid credentials";

	        Assert.assertEquals(actual,expected,"Invalid login error message validation failed");

	        System.out.println("Invalid Login Test Passed");

	        System.out.println("Invalid Login Passed");
	    }

          }
	}

	