package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import config.ConfigReader;
import pages.ProjectListPage;

public class ProjectListTest extends BaseTest {

    @Test(dependsOnGroups = "multiProjectUserLogin")
    public void verifyProjectExistsAndSelect() {
        ProjectListPage projectList = new ProjectListPage(driver);

        // Verify a project is present
        String projectToVerify = ConfigReader.get("project.name");
        Assert.assertTrue(projectList.isProjectPresent(projectToVerify), 
                "❌ Project not found: " + projectToVerify);

        // Select the project
        projectList.selectProject(projectToVerify);
        

        // Add further validation after clicking (like checking navigation)
    }
}
