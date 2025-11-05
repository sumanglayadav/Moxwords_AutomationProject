package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


import base.BasePage;

public class ProjectListPage extends BasePage {

    public ProjectListPage(WebDriver driver) {
        super(driver);
    }

 // All project cards
    @FindBy(xpath = "//div[@class='Smallbox1']")
    private List<WebElement> projectCards;

    // Get all project names
    public List<String> getAllProjectNames() {
        return projectCards.stream()
                .map(e -> e.getAttribute("title").trim())
                .toList();
    }

    // Verify if a project is present
    public boolean isProjectPresent(String projectName) {
        return projectCards.stream()
                .anyMatch(e -> e.getAttribute("title").trim().equalsIgnoreCase(projectName));
    }


    // Click on a specific project by name
    public void selectProject(String projectName) {
        for (WebElement project : projectCards) {
            if (project.getAttribute("title").trim().equalsIgnoreCase(projectName)) {
                project.click();
                break;
            }
        }
    }
}
