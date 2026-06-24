package tests;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.baseclass;
import pages.DashboardPage;
import pages.LoginPage;

public class LogoutTest extends baseclass
{
	@Test(groups = {"retest","regression"})
    public void verifyLogout()
	{
        LoginPage login =new LoginPage(driver);

	        login.enterUsername("Admin");
               
	        //this create error for screenshot real is admin123
	        login.enterPassword("admin123");

	        login.clickLogin();
	        
	        WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(20));

	        wait.until(ExpectedConditions.urlContains("dashboard"));


	        DashboardPage dashboard =new DashboardPage(driver);

	        dashboard.clickProfile();

	        dashboard.clickLogout();

	        Assert.assertTrue(driver.getCurrentUrl().contains("login"));

	        System.out.println("Logout Passed");
	    }

}
