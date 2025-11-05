package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class LogoutPage extends BasePage {
	
	
     public LogoutPage(WebDriver driver){
	 
	 super(driver);
 }

     
     
     @FindBy(id = "userDropdown")
     private WebElement userDropdown;
     @FindBy(xpath="//a[@href='/Account/Logout']")
     private WebElement logoutButton;
 	
     
 	public void Logout() {
 		
 		userDropdown.click();
 		logoutButton.click();
 		
 	}
 	
       
       
}
