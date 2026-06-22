package utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory
{
	public static WebDriver driver;
	
	
	public static void initdriver()
	{
		if(driver==null);
		
		WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        System.out.println("Browser launched");
	}
	
	public static WebDriver getdriver()
	{
		return driver;
		
	}
	
	public static void quitDriver() 
	{

        if (driver != null) 
        {
            driver.quit();
            driver = null;
        }
	
	
	
	
	}
}
