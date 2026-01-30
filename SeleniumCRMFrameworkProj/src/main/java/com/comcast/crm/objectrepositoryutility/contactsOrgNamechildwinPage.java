package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class contactsOrgNamechildwinPage {

	WebDriver driver;

	public contactsOrgNamechildwinPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(name="search_text")
	private WebElement searchtxtbx;
	
	@FindBy(name="search")
	private WebElement searchclck;
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement saveBtn;

	public WebElement getSaveBtn() {
		return saveBtn;
	}


	public WebElement getSearchtxtbx() {
		return searchtxtbx;
	}


	public WebElement getSearchclck() {
		return searchclck;
	}
	
	
	
	
}
