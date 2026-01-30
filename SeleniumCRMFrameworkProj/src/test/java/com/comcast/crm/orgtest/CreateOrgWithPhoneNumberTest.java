package com.comcast.crm.orgtest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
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
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationPage;

public class CreateOrgWithPhoneNumberTest {

	public static void main(String[] args) throws Exception {
		
		
			
			//create object
			FileUtility flib=new FileUtility();
			ExcelUtility elib=new ExcelUtility();
			JavaUtility jlib=new JavaUtility();
			
			//read common data from JSON file
			String Browser = flib.getDataFromPropertiesFile("browser");
			String URL = flib.getDataFromPropertiesFile("url");
			String Username = flib.getDataFromPropertiesFile("username");
			String Password = flib.getDataFromPropertiesFile("password");
			
		//generate the random number
		
			
			//read test script data from Excel file
			String Phoneno=elib.getDataFromExcel("sheet2",1,5);
			String orgname=elib.getDataFromExcel("sheet2",1,3)+jlib.getRandomNumber();
			
		
		WebDriver driver = null;

		if (Browser.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (Browser.equals("firefox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new ChromeDriver();
		}
		
		//step:1Login to app
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(URL);
		
		LoginPage lp=new LoginPage(driver);
		lp.loginToapp(Username, Password);
		
		//step 2:navigation to organisation module
		HomePage hp=new HomePage(driver);
		hp.getOrgLink().click();
		
		//Step3:Click on create organisation button
		OrganizationPage cnp=new OrganizationPage(driver);
		cnp.getCreateNewOrgBtn().click();
		
		//Step4:Enter all the details and create new organisation
		CreatingNewOrganizationPage cnop= new CreatingNewOrganizationPage(driver);
		cnop.sendOrgName(orgname, Phoneno);
		Thread.sleep(2000);
		//cnop.createorgWithPhoneNo(Phoneno);

		//driver.findElement(By.id("phone")).sendKeys(Phoneno);
		//driver.findElement(By.xpath("//input[@class='crmbutton small save']")).click();
		
		
		//String actPhoneno=driver.findElement(By.xpath("//td[@id='mouseArea_Phone']")).getText();
		OrganizationInfoPage oip=new  OrganizationInfoPage(driver);
		String actPhoneNo=oip.getPhoneNoTxtBx().getText();
		if(actPhoneNo.trim().equals(Phoneno))
		{
			System.out.println(Phoneno +"is verified==PASS");
		}
		else {
			System.out.println(Phoneno +" is not verified==FAIL");
		}
		
		
		hp.logout();
		driver.quit();



	}

}
