package hooks;

import utilities.DriverFactory;

public class Hooks
{
	public void setup()
	 {
		DriverFactory.initdriver();
	 }
	
	public void teardown()
	{
		DriverFactory.quitDriver();
	}

}
