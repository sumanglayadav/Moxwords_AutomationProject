package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LogoutPage;

public class LogoutTest extends BaseTest {
	
	@Test
	public void Logout() {
		
		LogoutPage logoutPage=new LogoutPage(driver);
		logoutPage.Logout();
		
	}

}
