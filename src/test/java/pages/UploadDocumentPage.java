package pages;

import java.io.File;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class UploadDocumentPage extends BasePage {

	public UploadDocumentPage(WebDriver driver) {
		super(driver);
	}
	
	// Locators
	@FindBy(id = "lnkUploadDoc")
    WebElement UploadDocLink;
	
    @FindBy(id = "docLanguage")
    WebElement inLanguageDropdown;
    
    @FindBy(css = "button.multiselect")
    WebElement languageDropdownButton;

    // All language options inside dropdown
    @FindBy(css = "div.multiselect-container.dropdown-menu.show label")
    List<WebElement> languageOptions;
    
    @FindBy(id = "fUpload")
    WebElement fileUploadInput;

    @FindBy(id = "project")   
    WebElement workspaceDropdown;
    
    @FindBy(id = "docQuality")   
    WebElement translationTypeDropdown;
    
    @FindBy(id = "cmbcategory")   
    WebElement contentTypeDropdown;
    
    @FindBy(id = "cmbpriority")   
    WebElement setPriorityDropdown;
    
    @FindBy(xpath="//div[@id=\"divlsp\"]//select[1]")   
    WebElement selectLSPDropdown;
    
    @FindBy(id ="translateHeaders")   
    WebElement translateHeadersCheckbox;
    
    @FindBy(id = "cmbuploadtype")   
    WebElement uploadTypeDropdown;
    
    @FindBy(id = "txtWords")   
    WebElement documentWordCountField;
    
    @FindBy(id = "isPrivateDoc")   
    WebElement privateDocCheckbox;
    
    @FindBy(id = "btnaddDocument")
    WebElement submitBtn;
    
    @FindBy(className = "tobedone")
   List<WebElement> languageCheckboxes;
    
    @FindBy(id="btnConfirmDocument")
    WebElement confirmButton;
    
   

    // Actions
    
    public void clickUploadDocument() {
    	UploadDocLink.click();
    }
    
    public void selectInLanguage(String language) {
        selectByVisibleText(inLanguageDropdown, language);
    }

 // Method to select multiple  out-languages
    public void selectOutLanguages(String... languages) {
        languageDropdownButton.click();
        for (String lang : languages) {
            for (WebElement option : languageOptions) {
                if (option.getText().equalsIgnoreCase(lang)) {
                    option.click();
                    break;
                }
            }
        }
        languageDropdownButton.click();
    }
    
 // Upload single file
    public void uploadSingleFile(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            throw new RuntimeException("❌ File not found: " + file.getAbsolutePath());
        }
        fileUploadInput.sendKeys(file.getAbsolutePath());
    }


    // Upload all files from a folder
    public void uploadAllFilesFromFolder(String folderPath) {
        File folder = new File(folderPath);
        File[] files = folder.listFiles();

        if (files == null || files.length == 0) {
            throw new RuntimeException("No files found in folder: " + folderPath);
        }

        StringBuilder allFiles = new StringBuilder();
        for (File file : files) {
            if (file.isFile()) {   // only pick files, not subfolders
                allFiles.append(file.getAbsolutePath()).append("\n");
            }
        }

        fileUploadInput.sendKeys(allFiles.toString().trim());
    }
    
    
    public void selectWorspace(String workspaceName) {
      selectByVisibleText(workspaceDropdown, workspaceName);
    }

    public void selectTranslationType(String translationType) {
    	selectByVisibleText(translationTypeDropdown, translationType);
    }
    public void selectContentType(String contentType) {
    	selectByVisibleText(contentTypeDropdown, contentType);
    }
    public void selectPriority(String priority) {
    	selectByVisibleText(setPriorityDropdown, priority);
    }
    public void selectLSP(String LSP) {
    	selectByVisibleText(selectLSPDropdown, LSP);
    }
    public void selectTranslateHeaders(boolean isTrue) {
    	if(isTrue=true)
    	translateHeadersCheckbox.click();
    	
    }    
    public void selectUploadType(String uploadType) {
    	selectByVisibleText(uploadTypeDropdown, uploadType);
    }
    
    public String getDocumentWordCount() {
    	
    	return documentWordCountField.getAttribute("value");
}
    
    public boolean privateDoc() {
    	return privateDocCheckbox.isSelected();	
    }

    public void clickSubmit() {
        submitBtn.click();
    }
    
   public boolean areAllCheckboxesSelected() {
	
	for(WebElement checkbox:languageCheckboxes )
		
	{
		if(!checkbox.isSelected()) {
			return false;
		}
		
	}
	return true;
}
  
   public void confirmAndRedirectToDocGrid() {
	   scrollAndClick(confirmButton);
	   WebElement docTitle=driver.findElement(By.xpath("//table[@id='grid']//span[normalize-space(text())='\\\" + fileName + \\\"']"));
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	    
	    // Wait until redirect finishes → Documents Grid visible
	    wait.until(ExpectedConditions.urlContains("/DocManager/Documents"));
	   
	   // wait.until(ExpectedConditions.visibilityOfElementLocated(docTitle));
	
   }



}


