package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationInfoPage {
WebDriver driver;
public OrganizationInfoPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy(className="dvHeaderText")
private WebElement headerMsg;

@FindBy(id="mouseArea_Industry")
private WebElement IndusTxt;

@FindBy(id="mouseArea_Type")
private WebElement TypeTxt;

@FindBy(xpath="//img[@src='themes/softed/images/Home.PNG']")
private WebElement HomeIcon;

@FindBy(xpath="//td[@id='mouseArea_Phone']")
private WebElement PhoneNoTxtBx;


public WebElement getHomeIcon() {
	return HomeIcon;
}

public WebElement getPhoneNoTxtBx() {
	return PhoneNoTxtBx;
}

public WebElement getTypeText() {
	return TypeTxt;
}

public WebElement getIndusText() {
	return IndusTxt;
}

public WebElement getHeaderMsg() {
	return headerMsg;
}


}
