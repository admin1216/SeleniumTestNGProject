package utilities;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentTest;

import BaseClass.baseclass;

public class ListenerClass implements ITestListener
{
	 ExtentTest test;

	    @Override
	    public void onTestStart(ITestResult result)
	    {

	        test = ExtentManager.getReport().createTest(result.getName());

	        System.out.println("Test Started");
	    }

	    @Override
	    public void onTestSuccess(ITestResult result) 
	    {
           test.pass("Test Passed");
           System.out.println("Test Passed");
	    }

	    @Override
	    public void onTestFailure(ITestResult result) 
	    {
	    	    test.fail(result.getThrowable());

	    	    Object currentClass = result.getInstance();

	    	    WebDriver driver =
	    	            ((baseclass) currentClass).driver;

	    	    if(driver != null)
	    	    {
	    	        ScreenshotUtility.captureScreenshot(
	    	                driver,
	    	                result.getName());
	    	    }

	    	    System.out.println("Test Failed");
	    	}
	     

           /*test.fail(result.getThrowable());
            System.out.println("Test Failed")*/;
	    

	    @Override
	    public void onTestSkipped(ITestResult result) 
	    {
             test.skip("Test Skipped");
	    }

	    @Override
	    public void onFinish(ITestContext context) 
	    {
	    	ExtentManager.getReport().flush();
        System.out.println("Extent Report Generated");
	    }

}