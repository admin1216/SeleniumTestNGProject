package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import BaseClass.baseclass;

public class LoginPage extends baseclass
{
	     WebDriver driver;

	    public LoginPage(WebDriver driver) 
	    {

	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    By username=By.name("username");

	    By password=By.name("password");

	    By loginButton=By.xpath("//button[@type='submit']");

	    By errorMessage=By.xpath("//p[text()='Invalid credentials']");

	    
	    public void enterUsername(String user) 
	    {
	    	WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(10));

	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
	        
	        
               driver.findElement(username).sendKeys(user);
	    }

	    public void enterPassword(String pass)
	    {
             driver.findElement(password).sendKeys(pass);
	    }

	    public void clickLogin()
	    {
               driver.findElement(loginButton).click();
	    }

	    
	    public String getErrorMessage()
	    {
	    	  WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(10));

	    	WebElement error =wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));

	    	    return error.getText();
	    }
	}




