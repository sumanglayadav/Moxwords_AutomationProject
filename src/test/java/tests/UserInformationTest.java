package tests;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import config.ConfigReader;
import pages.UserInformationPage;


public class UserInformationTest extends BaseTest {

	
	
	@Test( priority = 1)
	public void verifyUserName() {
		
		UserInformationPage userInfo=new UserInformationPage(driver);
		String expectedUserName=ConfigReader.get("singleProjectUser.name");
		String actualUserName=userInfo.userName.getText();
		Assert.assertEquals(actualUserName, expectedUserName,"Incorrect UserName");
	}
	@Test(priority=2)
	public void verifyUserRole() {
		UserInformationPage userInfo=new UserInformationPage(driver);
		String expectedUserName=ConfigReader.get("user.role.admin");
		
		String actualUserName=userInfo.userRole.getText();
		Assert.assertEquals(actualUserName, expectedUserName,"Incorrect User Role");
		
	}
	
	
}
