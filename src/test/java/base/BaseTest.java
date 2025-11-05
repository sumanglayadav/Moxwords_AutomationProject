package base;

import utils.DriverFactory;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;


public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        // Initialize driver
        DriverFactory.initDriver();
        driver = DriverFactory.getDriver();
        
    }

   // @AfterMethod
    public void tearDown() {
        // Quit driver after each test
        DriverFactory.quitDriver();
    }
}

