package com.comcast.crm.contacttest;

import java.io.FileInputStream;

import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.objectrepositoryutility.ContactInfoPage;
import com.comcast.crm.objectrepositoryutility.ContactMPage;
import com.comcast.crm.objectrepositoryutility.ContactPage;
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationPage;
import com.comcast.crm.objectrepositoryutility.contactsOrgNamechildwinPage;
import com.comcast.crm.orgtest.CreateOrganizationTest;

public class CreateContactWithOrgTest {

	public static void main(String[] args) throws IOException, InterruptedException {
//		//create object
//				FileUtility flib=new FileUtility();
//				ExcelUtility elib=new ExcelUtility();
//				JavaUtility jlib=new JavaUtility();
//				WebDriverUtility wlib=new WebDriverUtility();
//				
//				//read common data from JSON file
//				String Browser = flib.getDataFromPropertiesFile("browser");
//				String URL = flib.getDataFromPropertiesFile("url");
//				String Username = flib.getDataFromPropertiesFile("username");
//				String Password = flib.getDataFromPropertiesFile("password");
//				
			//generate the random number
			
				
				//read test script data from Excel file
				String contactLastName=eLib.getDataFromExcel("sheet2",1,2)+jLib.getRandomNumber();
				String orgname=eLib.getDataFromExcel("sheet2",1,3)+jLib.getRandomNumber();
		
//		WebDriver driver = null;
//
//		if (Browser.equals("chrome")) {
//			driver = new ChromeDriver();
//		} else if (Browser.equals("firefox")) {
//			driver = new FirefoxDriver();
//		} else {
//			driver = new ChromeDriver();
//		}
		
		//step:1Login to app
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.get(URL);
		
//		LoginPage lp=new LoginPage(driver);
//		lp.loginToapp(Username, Password);
		
		//step 2:navigation to organisation module
		HomePage hp=new HomePage(driver);
		hp.getOrgLink().click();
		
		
		//Step3:Click on create organisation button
		OrganizationPage cnp=new OrganizationPage(driver);
		cnp.getCreateNewOrgBtn().click();
		
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		cnop.createOrg(orgname);
		
		
		
		//Step4:Enter all the details and create new organisation
		//driver.findElement(By.name("accountname")).sendKeys(orgname);
		//driver.findElement(By.xpath("//input[@class='crmbutton small save']")).click();
		// CreatingNewOrganizationPage cnop=new  CreatingNewOrganizationPage(driver) ;
		//cnop.sendOrgName(orgname);
		
		  //step:5 //driver.findElement(By.linkText("Contacts")).click(); 
		//OrganizationInfoPage oip4=new OrganizationInfoPage(driver);
		//oip4.getHomeIcon().click();
		Thread.sleep(1000);
		HomePage hop=new HomePage(driver);
		 hop.getContactlink().click();
//		
//		//step6:
//		//driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
	ContactPage cp= new ContactPage(driver);
		cp.ContactImg.click();
//		
//		//step7:
//		driver.findElement(By.name("lastname")).sendKeys(contactLastName);
		ContactPage cp1= new ContactPage(driver);
		cp1.createLastName(contactLastName);
//		driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();
		ContactPage cp2= new ContactPage(driver);
		cp2.orgNameImg.click();
		
		  //switch to child window 
		 wlib.switchToTabOnURL(driver, "module=Accounts");
		 contactsOrgNamechildwinPage concp = new contactsOrgNamechildwinPage(driver);
		 concp.getSearchtxtbx().sendKeys(orgname);
		 concp.getSearchclck().click();
		 
		 // driver.findElement(By.name("search_text")).sendKeys(orgname);
		  //driver.findElement(By.name("search")).click();
		 Thread.sleep(1000);
		  driver.findElement(By.xpath("//a[text()='"+orgname+"']")).click();
		  
		  //switch to parent window
		  wlib.switchTOTabOnTitle(driver,"Contact&action");
		 //driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		  ContactInfoPage cip = new ContactInfoPage(driver);
		  cip.saveBtn.click();
		  //verify 
		 // String actOrgName=driver.findElement(By.id("mouseArea_Organization NametText();
		  ContactInfoPage cip1= new ContactInfoPage(driver);
			String actorgName=cip1.CorgNameEdt.getText();
			  if(actorgName.trim().equals(orgname)) 
			  {
			  System.out.println(orgname+"header verified==PASS");
			  }
			  else {
			  System.out.println(orgname+"header is not verified==FAIL");
			  }
		  
		//  String headerInfo=driver.findElement(By.xpath("//span[@class='dvHeaderText']")). getText();
		  ContactInfoPage cip11=new ContactInfoPage(driver);
			String actContactLName = cip11.CHeaderMsg.getText();
			
		  if(actContactLName.trim().contains(contactLastName)) 
		  {
		  System.out.println(contactLastName +"header verified==PASS");
		  } else {
		  System.out.println(contactLastName +"header is verified==FAIL");
		  }
		  
//		  driver.quit();
//		 
		}
	}
