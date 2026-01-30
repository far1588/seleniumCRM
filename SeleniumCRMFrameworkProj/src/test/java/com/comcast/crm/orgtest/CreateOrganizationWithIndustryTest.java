package com.comcast.crm.orgtest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationPage;

public class CreateOrganizationWithIndustryTest {

	public static void main(String[] args) throws IOException, InterruptedException {

		// create object
		FileUtility flib = new FileUtility();
		ExcelUtility elib = new ExcelUtility();
		JavaUtility jlib = new JavaUtility();

		// read common data from JSON file
		String Browser = flib.getDataFromPropertiesFile("browser");
		String URL = flib.getDataFromPropertiesFile("url");
		String Username = flib.getDataFromPropertiesFile("username");
		String Password = flib.getDataFromPropertiesFile("password");

		// generate the random number

		// read test script data from Excel file
		String industry = elib.getDataFromExcel("sheet2", 1, 4);
		String orgname = elib.getDataFromExcel("sheet2", 1, 3) + jlib.getRandomNumber();
		String type = elib.getDataFromExcel("sheet2", 1, 6);

		WebDriver driver = null;

		if (Browser.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (Browser.equals("firefox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new ChromeDriver();
		}
		// step:1Login to app
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(URL);

		LoginPage lp = new LoginPage(driver);
		lp.loginToapp(Username, Password);

		// step 2:navigation to organisation module
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();

		// Step3:Click on create organisation button
		// driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
		OrganizationPage cnp = new OrganizationPage(driver);
		cnp.getCreateNewOrgBtn().click();

		// Step4:Enter all the details and create new organisation
		// driver.findElement(By.name("accountname")).sendKeys(orgname);
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		cnop.createIndusANDType(orgname, industry, type);

		
		 
		 //driver.findElement(By.xpath("//input[@class='crmbutton small save']")).click();
		 
		 // CreatingNewOrganizationPage cnop1= new CreatingNewOrganizationPage(driver);
		  //cnop.getSaveBtn().click();
		  
		  
		  // String actIndustries=driver.findElement(By.id("mouseArea_Industry")).getText();
		  OrganizationInfoPage oip=new OrganizationInfoPage(driver);
		  String actIndus=oip.getIndusText().getText();
		  System.out.println(actIndus);
		  String actType =oip.getTypeText().getText();
		  System.out.println(actType);
		  
		  
		  //String actIndus=driver.findElement(By.id("mouseArea_Industry")).getText();
		  if(actIndus.trim().equals(industry))
		  { 
			  System.out.println(industry +"information is verified==PASS"); 
		  } 
		  else { System.out.println(industry+"infomation is not verified==FAIL");
		 } 
		  //String actType=driver.findElement(By.id("mouseArea_Type")).getText();
		  if(actType.trim().equals(type)) { 
			  System.out.println(type +"information is created ==PASS"); 
		  } 
		  else { 
			  System.out.println(type +"information is not created ==FAIL");
		  } 
		  hp.logout();
		  driver.quit();
		  
		  
		  
		  }

}
