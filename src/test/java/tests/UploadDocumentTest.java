package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.UploadDocumentPage;

public class UploadDocumentTest extends BaseTest {

	
	
	@Test(dependsOnGroups = "singleProjectUserLogin")
	public void uploadMultipleDocuments() {
		UploadDocumentPage uploadDoc=new UploadDocumentPage(driver);
		uploadDoc.clickUploadDocument();
		uploadDoc.selectInLanguage("English");
		uploadDoc.selectOutLanguages("Hindi","Tamil");
		uploadDoc.uploadAllFilesFromFolder("src/test/java/resources/TestFiles");
		uploadDoc.selectWorspace("28 Aug Project");
		uploadDoc.selectTranslationType("Mox Smart");
		uploadDoc.selectContentType("Default");
		uploadDoc.selectPriority("Normal");
		uploadDoc.selectLSP("Process9");
		uploadDoc.selectTranslateHeaders(true);
		uploadDoc.selectUploadType("New");
		uploadDoc.privateDoc();
	//	Assert.assertEquals(Integer.parseInt(uploadDoc.getDocumentWordCount()),14116);
		Assert.assertEquals(true, uploadDoc.privateDoc());
		uploadDoc.clickSubmit();
		Assert.assertEquals(uploadDoc.areAllCheckboxesSelected(), true);
		uploadDoc.confirmAndRedirectToDocGrid();	
		
	}
	@Test(dependsOnGroups = "singleProjectUserLogin")
	public void uploadSingleDocument() {
		UploadDocumentPage uploadDoc=new UploadDocumentPage(driver);
		uploadDoc.clickUploadDocument();
		uploadDoc.selectInLanguage("English");
		uploadDoc.selectOutLanguages("Hindi","Tamil");
		uploadDoc.uploadSingleFile("src/test/java/resources/TestFiles/11WLASTATISTICS492CD962C35241AE8D4E7161C4A0B910.csv");
		uploadDoc.selectWorspace("28 Aug Project");
		uploadDoc.selectTranslationType("Mox Smart");
		uploadDoc.selectContentType("Default");
		uploadDoc.selectPriority("Normal");
		uploadDoc.selectLSP("Process9");
		uploadDoc.selectTranslateHeaders(true);
		uploadDoc.selectUploadType("New");
		uploadDoc.privateDoc();
		Assert.assertEquals(Integer.parseInt(uploadDoc.getDocumentWordCount()),87);
		Assert.assertEquals(true, uploadDoc.privateDoc());
		uploadDoc.clickSubmit();
		Assert.assertEquals(uploadDoc.areAllCheckboxesSelected(), true);
		uploadDoc.confirmAndRedirectToDocGrid();	
		
	}
	
	
	
}
