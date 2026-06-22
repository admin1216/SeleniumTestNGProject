package BaseClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class baseclass
{
	public static WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		System.out.println(driver.getCurrentUrl());
	}
	
	
	@AfterMethod()
public void teardown()
   {
	//driver.quit();
	}
	
	/*    public void teardown(ITestResult result)
{
    if(ITestResult.FAILURE == result.getStatus())
    {
        ScreenshotUtility.captureScreenshot(
                driver,
                result.getName());
    }

    driver.quit();
}   */
}
