package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashboardPage {

	 WebDriver driver;

	    public DashboardPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    // Dashboard Heading
	    By dashboard =
	            By.xpath("//h6[contains(text(),'Dashboard')]");

	    // Profile Dropdown
	    By profile =
	            By.xpath("//span[contains(@class,'oxd-userdropdown-tab')]");

	    // Logout Link
	    By logout =
	            By.xpath("//a[text()='Logout']");

	    // Verify Dashboard Page
	    public boolean verifyDashboard() {

	    	WebDriverWait wait =
	                new WebDriverWait(driver,
	                Duration.ofSeconds(20));

	        wait.until(
	                ExpectedConditions.urlContains("dashboard"));

	        return driver.getCurrentUrl()
	                .contains("dashboard");
	    }

	    // Click Profile Icon
	    public void clickProfile() {

	        WebDriverWait wait =
	                new WebDriverWait(driver, Duration.ofSeconds(20));

	        WebElement profileElement =
	                wait.until(
	                ExpectedConditions.elementToBeClickable(
	                profile));

	        profileElement.click();
	    }

	    // Click Logout
	    public void clickLogout() {

	        WebDriverWait wait =
	                new WebDriverWait(driver, Duration.ofSeconds(20));

	        WebElement logoutElement =
	                wait.until(
	                ExpectedConditions.elementToBeClickable(
	                logout));

	        logoutElement.click();
	    }
	
}