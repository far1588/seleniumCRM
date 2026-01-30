package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactMPage {
	
	
	WebDriver driver;

	public ContactMPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="//img[@alt='Create Contact...']")
	private WebElement contactbtn;
	
	public WebElement getContactbtn() {
		return contactbtn;
	}
}
