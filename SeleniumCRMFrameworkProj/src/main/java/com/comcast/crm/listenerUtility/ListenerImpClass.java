package com.comcast.crm.listenerUtility;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.devtools.v130.page.model.Screenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;

import hooks.BaseClass;

public class ListenerImpClass implements ITestListener,ISuiteListener {
	public ExtentSparkReporter spark;
	public static ExtentReports report;
	ExtentTest test;
	
	@Override
	public void onStart(ISuite suite) {
	System.out.println("report config");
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

	@Override
	public void onFinish(ISuite suite) {
		System.out.println("report backup");
		report.flush();
	}

	@Override
	public void onTestStart(ITestResult result) {
	System.out.println("=="+result.getMethod().getMethodName()+">==START==");
	 test=report.createTest(result.getMethod().getMethodName());
	 UtilityClassObject.setTest(test);
	 test.log(Status.INFO,result.getMethod().getMethodName()+"==>STARTED<==");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("=="+result.getMethod().getMethodName()+">==END==");
		 test.log(Status.PASS,result.getMethod().getMethodName()+"==>COMPLETED<==");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testName=result.getMethod().getMethodName();
		TakesScreenshot edriver=(TakesScreenshot)BaseClass.driver;
		String filepath=edriver.getScreenshotAs(OutputType.BASE64);
		
		String time=new Date().toString().replace("","_").replace(":","_");
		test.addScreenCaptureFromBase64String(filepath,testName+"_"+time);
		 test.log(Status.FAIL,result.getMethod().getMethodName()+"==>FAILED<==");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onStart(context);
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onFinish(context);
	}


}
