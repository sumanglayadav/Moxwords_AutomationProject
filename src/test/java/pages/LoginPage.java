package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


import base.BasePage;

public class LoginPage extends BasePage{
	
	public LoginPage(WebDriver driver) {
        super(driver);
    }
    // PageFactory locators

	@FindBy(id="Input_Email")
	WebElement emailField;
	@FindBy(id="Input_Password")
	WebElement passwordField;
	@FindBy(id="login-submit")
	WebElement loginButton;
	
	
    // Actions

	public void login(String userName, String password) {
		
		emailField.sendKeys(userName);
		passwordField.sendKeys(password);
		loginButton.click();
		
		
	}
	

}
