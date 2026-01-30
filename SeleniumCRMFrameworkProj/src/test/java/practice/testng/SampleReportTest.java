package practice.testng;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class SampleReportTest {
	
	ExtentReports report;
@BeforeSuite
public void configBS() {
	//spark report config
			ExtentSparkReporter spark=new ExtentSparkReporter("./AdvancedReport/report.html");
			spark.config().setDocumentTitle("CRM Test Suite Results");
			spark.config().setReportName("CRM report");
			spark.config().setTheme(Theme.DARK);
			
			//add evn info and create test
			 report= new ExtentReports();
			report.attachReporter(spark);
			report.setSystemInfo("OS","WINDOW-10");
			report.setSystemInfo("Browser","Chrome-100");
			
}
@AfterSuite
public void configAS() {
	report.flush();
}
	
	
	@Test
	public void createContactTest(){
		ExtentTest test=report.createTest("createContactTest");
	test.log(Status.INFO, "login to app"); 
	test.log(Status.INFO, "navigate to contact page");
	test.log(Status.INFO, "create contact");
	if("HDFC".equals("HDFC")) {
		test.log(Status.PASS, "contact is created");
	}
	else {
		test.log(Status.FAIL, "contact is not created");
	}
	}
	
	@Test
	public void createContactWithORGTest(){
		ExtentTest test=report.createTest("createContactWithORGTest");
	test.log(Status.INFO, "login to app"); 
	test.log(Status.INFO, "navigate to contact page");
	test.log(Status.INFO, "create contact");
	if("HDFC".equals("HDFC")) {
		test.log(Status.PASS, "contact is created");
	}
	else {
		test.log(Status.FAIL, "contact is not created");
	}
	}
	@Test
	public void createContactWithPhoneNumberTest(){
		ExtentTest test=report.createTest("createContactWithPhoneNumberTest");
	test.log(Status.INFO, "login to app"); 
	test.log(Status.INFO, "navigate to contact page");
	test.log(Status.INFO, "create contact");
	if("HDFC".equals("HDFC")) {
		test.log(Status.PASS, "contact is created");
	}
	else {
		test.log(Status.FAIL, "contact is not created");
	}
	}	
}
