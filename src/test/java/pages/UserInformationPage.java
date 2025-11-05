package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


import base.BasePage;

public class UserInformationPage extends BasePage {
	
    public UserInformationPage(WebDriver driver) {
        super(driver);
    }

	
	@FindBy(xpath="//a[@id='userDropdown']//span[1]")
	public WebElement userName;
	@FindBy(xpath="//a[@id='userDropdown']//span[2]")
	public WebElement userRole;
    @FindBy(id = "userDropdown")
    private WebElement userDropdown;

    
    
    
 
	

}
