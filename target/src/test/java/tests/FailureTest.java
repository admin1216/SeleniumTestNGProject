package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class FailureTest 
{
	@Test
    public void verifyFailure()
    {
        System.out.println("This test will fail");

        Assert.assertTrue(false);
    }


}
