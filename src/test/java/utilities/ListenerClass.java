package utilities;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentTest;

import BaseClass.baseclass;

public class ListenerClass extends baseclass implements ITestListener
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
	    	 
	    	String screenshotPath =
	    		    ScreenshotUtility.captureScreenshot(baseclass.driver, result.getName());

	         test.fail(result.getThrowable());

	         try {
	             test.addScreenCaptureFromPath(screenshotPath);
	         }
	         catch(Exception e)
	         {
	             e.printStackTrace();
	         }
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
