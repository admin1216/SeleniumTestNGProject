package BaseClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;


public class baseclass
{
	public static WebDriver driver;
	
	@BeforeClass
	public void setup()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		System.out.println(driver.getCurrentUrl());
	}
	
	
	@AfterClass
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
