package base;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this); 
    }

    protected WebElement waitForVisibility(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }
    public void scrollAndClick(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        int maxScrolls = 20;  // safety stop to avoid infinite loop

        for (int i = 0; i < maxScrolls; i++) {
            try {
                if (element.isDisplayed() && element.isEnabled()) {
                    wait.until(ExpectedConditions.elementToBeClickable(element));
                    element.click();
                    System.out.println("✅ Clicked element successfully");
                    return;
                }
            } catch (Exception e) {
                // element not in view yet, continue scrolling
            }
            js.executeScript("window.scrollBy(0, 500);");  // scroll down step by step
            try { Thread.sleep(500); } catch (InterruptedException e) {} // allow lazy load
        }
        throw new RuntimeException("❌ Could not click element after scrolling");
    }

    protected void click(WebElement element) {
        waitForVisibility(element).click();
    }

    protected void type(WebElement element, String text) {
        waitForVisibility(element).clear();
        waitForVisibility(element).sendKeys(text);
    }

    protected String getText(WebElement element) {
        return waitForVisibility(element).getText();
    }


    /**
     * Select dropdown by visible text
     */
    public void selectByVisibleText(WebElement element, String text) {
        Select select = new Select(element);
        select.selectByVisibleText(text);
    }

    /**
     * Select dropdown by value
     */
    public void selectByValue(WebElement element, String value) {
        Select select = new Select(element);
        select.selectByValue(value);
    }

    /**
     * Select dropdown by index
     */
    public void selectByIndex(WebElement element, int index) {
        Select select = new Select(element);
        select.selectByIndex(index);
    }

    /**
     * Select multiple values (for multi-select dropdowns)
     */
    public void selectMultiple(WebElement element, String... values) {
        Select select = new Select(element);
        for (String val : values) {
            select.selectByVisibleText(val);
        }
    }
    public String takeScreenshot(String fileName) {
        String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        String path = "screenshots/" + fileName + "_" + timestamp + ".png";
        File srcFile = ((org.openqa.selenium.TakesScreenshot) driver).getScreenshotAs(org.openqa.selenium.OutputType.FILE);
        try {
            Files.createDirectories(new File("screenshots").toPath());
            Files.copy(srcFile.toPath(), new File(path).toPath());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return path;
    }
}
