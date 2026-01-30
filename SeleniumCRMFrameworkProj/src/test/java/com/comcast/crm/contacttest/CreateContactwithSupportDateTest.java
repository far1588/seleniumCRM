package com.comcast.crm.contacttest;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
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
import com.comcast.crm.objectrepositoryutility.ContactInfoPage;
import com.comcast.crm.objectrepositoryutility.ContactMPage;
import com.comcast.crm.objectrepositoryutility.ContactPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;

public class CreateContactwithSupportDateTest {

	public static void main(String[] args) throws IOException, InterruptedException {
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
		String lastName=elib.getDataFromExcel("sheet2",1,2)+jlib.getRandomNumber();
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
		hp.getContactlink().click();
		
		//Step3:Click on create organisation button
		ContactMPage cmp=new ContactMPage(driver);
		cmp.getContactbtn().click();
		
		//Step4:Enter all the details and create new organisation
		String StartDate=jlib.getSystemDateYYYYDDMM();
		String endDate=jlib.getRequiredDateYYYYDDMM(30);
		
		//driver.findElement(By.name("lastname")).sendKeys(lastName);
		ContactPage cp=new ContactPage(driver);
		cp.createLastNameNsDNeD(lastName, StartDate, endDate);
		
		
		//driver.findElement(By.name("support_start_date")).clear();
		//driver.findElement(By.name("support_start_date")).sendKeys(StartDate);
		//driver.findElement(By.name("support_end_date")).clear();
		//driver.findElement(By.name("support_end_date")).sendKeys(endDate);
		
		//driver.findElement(By.xpath("//input[@class='crmbutton small save']")).click();
		Thread.sleep(1000);
		//verify Header phone number info expected result
		//String actStartDate=driver.findElement(By.id("mouseArea_Support Start Date")).getText();
	
		ContactInfoPage cip= new ContactInfoPage(driver);
		String actstartDate = cip.StartDateMsg.getText();
		
		if(actstartDate.trim().equals(StartDate))
		{
			System.out.println(StartDate +"header verified==PASS");
		}
		else {
			System.out.println(StartDate +"header is not verified==FAIL");
		}
		//String actendData=driver.findElement(By.id("mouseArea_Support End Date")).getText();
		//ContactInfoPage cip1= new ContactInfoPage(driver);
		String actendData = cip.EndDateMsg.getText();
		if(actendData.trim().equals(endDate))
		{
			System.out.println(endDate +"information is created ==PASS");
		}
		else {
			System.out.println(endDate +"information is not created ==FAIL");
		}
		
		driver.quit();


	}

}
