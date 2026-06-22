package utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader 
{
  static Properties prop;
  
  public ConfigReader()
  {
	  try
	  {
		  FileInputStream fis =new FileInputStream("src/test/resources/config.properties");
          
          prop=new Properties();

          prop.load(fis);
	  }
	  catch(Exception e)
      {

          e.printStackTrace();
      }
	  
  }	  
	  
	  public static String getBrowser() 
	    {
	        return prop.getProperty("browser");
	    }
	    
	    public static String getUrl()
	    {
	        return prop.getProperty("url");
	    }
	         //scanario   1
	    public static String getUsername()
	    {
	        return prop.getProperty("username");
	    }

	    public static String getPassword() 
	    {
	        return prop.getProperty("password");
	    }
  }
  
  
  
  
  
  
  
 

