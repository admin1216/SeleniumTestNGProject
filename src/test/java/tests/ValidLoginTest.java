package tests;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.baseclass;
import pages.DashboardPage;
import pages.LoginPage;
import utilities.DBUtility;

public class ValidLoginTest extends baseclass
{
	   @Test(groups = {"regression"})
	    public void verifyValidLogin() throws InterruptedException, SQLException {
                 
		  //used for read from MySQl line 21 to 31 and start from 35 is same as selenium
		  Connection con = DBUtility.connectDB();

		  Statement stmt = con.createStatement();

		  ResultSet rs = stmt.executeQuery(
		          "SELECT username,password FROM login_data WHERE id=1");

		  if(rs.next())
		  {
		      String username = rs.getString("username");
		      String password = rs.getString("password");

		  
		  
	        LoginPage login = new LoginPage(driver);

	        /*login.enterUsername("Admin");
	        login.enterPassword("admin123");*/
	        login.enterUsername(username);
	        login.enterPassword(password);
	        
	        login.clickLogin();

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        System.out.println("Current URL = "+ driver.getCurrentUrl());

	        DashboardPage dashboard =
	                new DashboardPage(driver);

	        Assert.assertTrue(
	                dashboard.verifyDashboard());

	        System.out.println("Valid Login Passed");
	    }
	

}
}