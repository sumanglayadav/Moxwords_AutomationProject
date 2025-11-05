package tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import config.ConfigReader;
import pages.LoginPage;
import utils.DriverFactory;

public class WorkflowTest {

    protected WebDriver driver;
    protected WebDriverWait wait;

    @FindBy(id = "Input_Email")
    WebElement emailField;
    @FindBy(id = "Input_Password")
    WebElement passwordField;
    @FindBy(id = "login-submit")
    WebElement loginButton;

    @FindBy(xpath = "//a[@id='userDropdown']//span[1]")
    WebElement userName;
    @FindBy(xpath = "//a[@id='userDropdown']//span[2]")
    WebElement userRole;
    @FindBy(id = "userDropdown")
    WebElement userDropdown;
    @FindBy(xpath = "//a[@href='/Account/Logout']")
    WebElement logoutButton;

    String baseUrl = ConfigReader.get("baseUrl");

    @Test
    public void demoSingleProjectUser_Login() {
        DriverFactory.initDriver();
        driver = DriverFactory.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);  // initialize PageFactory elements

        driver.get(baseUrl);

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("singleProjectUser.email"), ConfigReader.get("singleProjectUser.password"));

        String expectedUrl = ConfigReader.get("workspacePageUrl");
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl, expectedUrl, "Login failed: URL mismatch");
        Assert.assertEquals(driver.getTitle(), "MoxWords - Document translation service", "Login failed: Incorrect page title");
        System.out.println(userName.getText());
        userDropdown.click();
        logoutButton.click();
        
    }
}
