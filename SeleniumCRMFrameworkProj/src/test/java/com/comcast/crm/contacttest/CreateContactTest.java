package com.comcast.crm.contacttest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.objectrepositoryutility.ContactInfoPage;
import com.comcast.crm.objectrepositoryutility.ContactMPage;
import com.comcast.crm.objectrepositoryutility.ContactPage;
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.crm.objectrepositoryutility.OrganizationPage;
import com.comcast.crm.objectrepositoryutility.contactsOrgNamechildwinPage;
@Listeners
public class CreateContactTest extends BaseClass{

	@Test(groups="smokeTest")
	
	public void createContacttTest() throws EncryptedDocumentException, IOException {

		UtilityClassObject.getTest().log(Status.INFO, "read data from excel");
		String lastName = eLib.getDataFromExcel("sheet2", 1, 2) + jLib.getRandomNumber();

		// step 2:navigation to organisation module
		UtilityClassObject.getTest().log(Status.INFO, "read data from excel");
		HomePage hp = new HomePage(driver);
		hp.getContactlink().click();

		// Step3:Click on create contact button
		UtilityClassObject.getTest().log(Status.INFO, "navigate to contact page");
		ContactMPage cmp = new ContactMPage(driver);
		cmp.getContactbtn().click();

		// Step4:Enter all the details and create new contact
		UtilityClassObject.getTest().log(Status.INFO, "enter lastname");
		ContactPage cp = new ContactPage(driver);
		cp.createLastName(lastName);
		// driver.findElement(By.name("lastname")).sendKeys(lastname);

		// driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		UtilityClassObject.getTest().log(Status.INFO, "click on save button");
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		cnop.getSaveBtn().click();

		ContactInfoPage cip = new ContactInfoPage(driver);
		UtilityClassObject.getTest().log(Status.INFO, "get header msg");
		String actContactName = cip.CHeaderMsg.getText();

		// String actLastName=driver.findElement(By.id("mouseArea_Last
		// Name")).getText();
		UtilityClassObject.getTest().log(Status.INFO, "verify lastname");
		if (actContactName.trim().equals(lastName)) {
			System.out.println(lastName + "information verified==PASS");
		} else {
			System.out.println(lastName + "information is not verified==FAIL");
		}
	}

	@Test(groups= {"smokeTest","regressionTest"})
	public void createContactWithOrgTest() throws InterruptedException, EncryptedDocumentException, IOException {

		// read test script data from Excel file
		String contactLastName = eLib.getDataFromExcel("sheet2", 1, 2) + jLib.getRandomNumber();
		String orgname = eLib.getDataFromExcel("sheet2", 1, 3) + jLib.getRandomNumber();

//step 2:navigation to organisation module
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();

//Step3:Click on create organisation button
		OrganizationPage cnp = new OrganizationPage(driver);
		cnp.getCreateNewOrgBtn().click();

		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		cnop.createOrg(orgname);
		Thread.sleep(1000);
		HomePage hop = new HomePage(driver);
		hop.getContactlink().click();

		ContactPage cp = new ContactPage(driver);
		cp.ContactImg.click();

//step7:

		ContactPage cp1 = new ContactPage(driver);
		cp1.createLastName(contactLastName);
		;
		ContactPage cp2 = new ContactPage(driver);
		cp2.orgNameImg.click();

//switch to child window 
		wLib.switchToTabOnURL(driver, "module=Accounts");
		contactsOrgNamechildwinPage concp = new contactsOrgNamechildwinPage(driver);
		concp.getSearchtxtbx().sendKeys(orgname);
		concp.getSearchclck().click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[text()='" + orgname + "']")).click();

//switch to parent window
		wLib.switchTOTabOnTitle(driver, "Contact&action");

		ContactInfoPage cip = new ContactInfoPage(driver);
		cip.saveBtn.click();
//verify 
		ContactInfoPage cip1 = new ContactInfoPage(driver);
		String actorgName = cip1.CorgNameEdt.getText();
		if (actorgName.trim().equals(orgname)) {
			System.out.println(orgname + "header verified==PASS");
		} else {
			System.out.println(orgname + "header is not verified==FAIL");
		}

		ContactInfoPage cip11 = new ContactInfoPage(driver);
		String actContactLName = cip11.CHeaderMsg.getText();

		if (actContactLName.trim().contains(contactLastName)) {
			System.out.println(contactLastName + "header verified==PASS");
		} else {
			System.out.println(contactLastName + "header is verified==FAIL");
		}
	}

	@Test(groups= {"smokeTest","regressionTest"})
	public void createContactwithSupportDateTest()
			throws InterruptedException, EncryptedDocumentException, IOException {

		// read test script data from Excel file
		String lastName = eLib.getDataFromExcel("sheet2", 1, 2) + jLib.getRandomNumber();
		String orgname = eLib.getDataFromExcel("sheet2", 1, 3) + jLib.getRandomNumber();

		// step 2:navigation to organisation module
		HomePage hp = new HomePage(driver);
		hp.getContactlink().click();

		// Step3:Click on create organisation button
		ContactMPage cmp = new ContactMPage(driver);
		cmp.getContactbtn().click();

		// Step4:Enter all the details and create new organisation
		String StartDate = jLib.getSystemDateYYYYDDMM();
		String endDate = jLib.getRequiredDateYYYYDDMM(30);

		// driver.findElement(By.name("lastname")).sendKeys(lastName);
		ContactPage cp = new ContactPage(driver);
		cp.createLastNameNsDNeD(lastName, StartDate, endDate);
		Thread.sleep(1000);

		ContactInfoPage cip = new ContactInfoPage(driver);
		String actstartDate = cip.StartDateMsg.getText();

		if (actstartDate.trim().equals(StartDate)) {
			System.out.println(StartDate + "header verified==PASS");
		} else {
			System.out.println(StartDate + "header is not verified==FAIL");
		}
		String actendData = cip.EndDateMsg.getText();
		if (actendData.trim().equals(endDate)) {
			System.out.println(endDate + "information is created ==PASS");
		} else {
			System.out.println(endDate + "information is not created ==FAIL");
		}
	}
}
