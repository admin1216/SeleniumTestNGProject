package utilities;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtility 
{
	public static String captureScreenshot(WebDriver driver,String testName)
	{
	    if(driver == null)
	    {
	        System.out.println("Driver is null. Screenshot skipped.");
	        return null;
	    }

	    String path ="screenshots/" + testName + ".png";

	    File src = ((TakesScreenshot)driver)
	            .getScreenshotAs(OutputType.FILE);

	    try
	    {
	        FileUtils.copyFile(src, new File(path));
	    }
	    catch(IOException e)
	    {
	        e.printStackTrace();
	    }

	    return path;
	}
}