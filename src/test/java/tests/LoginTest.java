package tests;
import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import config.ConfigReader;
import pages.LoginPage;
import base.BaseTest;

public class LoginTest extends BaseTest {
	
	String baseUrl = ConfigReader.get("baseUrl");
	
    
	
	@Test(groups="singleProjectUserLogin")
	public void singleProjectUser_Login() {
		driver.get(baseUrl);
		LoginPage loginPage=new LoginPage(driver);
        
		loginPage.login(ConfigReader.get("singleProjectUser.email"),ConfigReader.get("singleProjectUser.password"));
			
		String expectedUrl = ConfigReader.get("workspacePageUrl");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.urlToBe(expectedUrl));

	    String actualUrl = driver.getCurrentUrl();
	    Assert.assertEquals(actualUrl, expectedUrl, "Login failed: URL mismatch");
	    wait.until(ExpectedConditions.titleIs("MoxWords - Document translation service"));
		 Assert.assertEquals(driver.getTitle(), "MoxWords - Document translation service","Login failed: Incorrect page title");
		
	}
	@Test(groups = "multiProjectUserLogin")
	public void multiProjectUser_Login() {
		
		driver.get(baseUrl);
		LoginPage loginPage=new LoginPage(driver);
		loginPage.login(ConfigReader.get("multiProjectUser.email"),ConfigReader.get("multiProjectUser.password"));
			
		String expectedUrl = ConfigReader.get("projectsListPageUrl");
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 wait.until(ExpectedConditions.urlToBe(expectedUrl));
		String actualUrl = driver.getCurrentUrl();
		 Assert.assertEquals(actualUrl, expectedUrl, "Login failed: URL mismatch");
		 wait.until(ExpectedConditions.titleIs("Project List - Authentication"));
		 Assert.assertEquals(driver.getTitle(), "Project List - Authentication","Login failed: Incorrect page title");
		 System.out.println("Login successfully");

	}
	
	
	
	
	
	
}


