package com.comcast.crm.orgtest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationPage;

public class CreateOrganizationTest extends BaseClass {

	@Test(groups= {"smokeTest","regressionTest"})
	public void createOrganization() throws EncryptedDocumentException, IOException {
		String orgname = eLib.getDataFromExcel("sheet2", 1, 3) + jLib.getRandomNumber();

//step 2:navigation to organisation module
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();

		OrganizationPage cnp = new OrganizationPage(driver);
		cnp.getCreateNewOrgBtn().click();

		// Step4:Enter all the details and create new organisation
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		cnop.createOrg(orgname);

		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		String actorgName = oip.getHeaderMsg().getText();

		if (actorgName.contains(orgname)) {
			System.out.println(orgname + "name is verified ==PASS");
		} else {
			System.out.println(orgname + "name is not verified");
		}
	}

	@Test(groups= "smokeTest")
	public void createOrganizationTest() throws EncryptedDocumentException, IOException {

		// read test script data from Excel file
		String industry = eLib.getDataFromExcel("sheet2", 1, 4);
		String orgname = eLib.getDataFromExcel("sheet2", 1, 3) + jLib.getRandomNumber();
		String type = eLib.getDataFromExcel("sheet2", 1, 6);

		// step 2:navigation to organisation module
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();

		OrganizationPage cnp = new OrganizationPage(driver);
		cnp.getCreateNewOrgBtn().click();

		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		cnop.createIndusANDType(orgname, industry, type);

		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		String actIndus = oip.getIndusText().getText();
		System.out.println(actIndus);
		String actType = oip.getTypeText().getText();
		System.out.println(actType);

		if (actIndus.trim().equals(industry)) {
			System.out.println(industry + "information is verified==PASS");
		} else {
			System.out.println(industry + "infomation is not verified==FAIL");
		}
		// String actType=driver.findElement(By.id("mouseArea_Type")).getText();
		if (actType.trim().equals(type)) {
			System.out.println(type + "information is created ==PASS");
		} else {
			System.out.println(type + "information is not created ==FAIL");
		}
	}

	@Test(groups= {"smokeTest","regressionTest"})
	public void createOrgWithPhoneNumberTest() throws EncryptedDocumentException, IOException, InterruptedException {

		// read test script data from Excel file
		String Phoneno = eLib.getDataFromExcel("sheet2", 1, 5);
		String orgname = eLib.getDataFromExcel("sheet2", 1, 3) + jLib.getRandomNumber();

//step 2:navigation to organisation module
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();

//Step3:Click on create organisation button
		OrganizationPage cnp = new OrganizationPage(driver);
		cnp.getCreateNewOrgBtn().click();

//Step4:Enter all the details and create new organisation
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		cnop.sendOrgName(orgname, Phoneno);
		Thread.sleep(2000);

		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		String actPhoneNo = oip.getPhoneNoTxtBx().getText();
		if (actPhoneNo.trim().equals(Phoneno)) {
			System.out.println(Phoneno + "is verified==PASS");
		} else {
			System.out.println(Phoneno + " is not verified==FAIL");
		}
	}
}
