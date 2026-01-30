package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactInfoPage {
	WebDriver driver;

	public ContactInfoPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	public WebElement saveBtn;

	@FindBy(id="mouseArea_Support Start Date")
	public WebElement StartDateMsg;
	
	
	public WebElement getStartDatetxt() {
		return StartDateMsg;
	}

	
	public WebElement getEndDatetxt() {
		return EndDateMsg;
	}
	@FindBy(id="mouseArea_Support End Date")
	public WebElement EndDateMsg;
	
	public WebElement getSaveBtn() {
		return saveBtn;
	}
	@FindBy(id="mouseArea_Last Name")
	public WebElement CHeaderMsg;
	
	@FindBy(id="mouseArea_Organization Name")
	public WebElement CorgNameEdt;



	public WebElement getCorgNameEdt() {
		return CorgNameEdt;
	}

	public WebElement getCHeaderMsg() {
		return CHeaderMsg;
	}
}
