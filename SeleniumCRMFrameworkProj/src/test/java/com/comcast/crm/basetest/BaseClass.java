package com.comcast.crm.basetest;

import java.io.IOException;
import java.sql.SQLException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.generic.databaseutility.DataBaseUtility;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.fileutility.JSONUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;

public class BaseClass {
	
	public FileUtility fLib=new FileUtility();
	public ExcelUtility eLib=new ExcelUtility();
	public JSONUtility jsLib=new JSONUtility();
	public JavaUtility jLib=new JavaUtility();
	public DataBaseUtility dbLib=new DataBaseUtility();
	public WebDriverUtility wLib= new WebDriverUtility();
	public  static WebDriver sdriver;
	public WebDriver driver;

	
@BeforeSuite(groups= {"smokeTest","regressionTest"})
public void configBS() throws SQLException {
	System.out.println("==connect to DB, Report config==");
	dbLib.getDbconnection();
	
	
}

@BeforeClass(groups= {"smokeTest","regressionTest"})
public void configBC() throws IOException {
	System.out.println("==Launch the Browser==");
	String Browser=fLib.getDataFromPropertiesFile("browser");
	
	if(Browser.equals("chrome")) {
		driver = new ChromeDriver();
	} else if (Browser.equals("firefox")) {
		driver = new FirefoxDriver();
	} else {
		driver = new ChromeDriver();
	}
	sdriver=driver;
	UtilityClassObject.setDriver(driver);
	}

@BeforeMethod(groups= {"smokeTest","regressionTest"})
public void configBM() throws IOException {
	System.out.println("==login==");
//	String Browser = fLib.getDataFromPropertiesFile("browser");
	String URL = fLib.getDataFromPropertiesFile("url");
	String Username = fLib.getDataFromPropertiesFile("username");
	String Password = fLib.getDataFromPropertiesFile("password");
	LoginPage lp=new LoginPage(driver);
	lp.loginToapp(URL, Username, Password);
}
@AfterMethod(groups= {"smokeTest","regressionTest"})
public void configAM() {
	System.out.println("==logout==");
	 HomePage hp=new  HomePage(driver);
	 hp.logout();
}
@AfterClass(groups= {"smokeTest","regressionTest"})
public void configAC() {
	System.out.println("==close the browser==");
	driver.quit();
}
@AfterSuite(groups= {"smokeTest","regressionTest"})
public void configAS() {
	System.out.println("==closeDB,report backup==");
	dbLib.closeDbConnection();
	
}
}


