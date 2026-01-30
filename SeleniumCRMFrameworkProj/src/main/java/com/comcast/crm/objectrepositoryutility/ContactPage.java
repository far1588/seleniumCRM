package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.JavaUtility;

public class ContactPage {


	WebDriver driver;

	public ContactPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	
	@FindBy(name="lastname")
	public WebElement lastNameEdt;
	
	@FindBy(xpath="//img[@title='Create Contact...']")
	public WebElement ContactImg;
	
	@FindBy(xpath="//input[@name='account_name']/following-sibling::img")
	public WebElement orgNameImg;
	
	@FindBy(name="support_start_date")
	public 	WebElement startDate;
	
	@FindBy(name="support_end_date")
	public WebElement EndDate;
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	public WebElement saveBtn;
	
	public WebElement getStartDate() {
		return startDate;
	}

	
	public WebElement getEndDate() {
		return EndDate;
	}

	public WebElement getOrgNameImg() {
		return orgNameImg;
	}

	/**
	 * @return the saveBtn
	 */
	public WebElement getSaveBtn() {
		return saveBtn;
	}


	public WebElement getContactImg() {
		return ContactImg;
	}
	public void createLastName(String lastName) {
		lastNameEdt.sendKeys(lastName);
	}

	public void createLastNameNsDNeD(String lastName,String StartDate,String endDate) {
		lastNameEdt.sendKeys(lastName);
		startDate.clear();
		startDate.sendKeys(StartDate);
		EndDate.clear();
		EndDate.sendKeys(endDate);
		 saveBtn.click();

	}

	public WebElement getLastNameEdt() {
		return lastNameEdt;
	}
	
}
