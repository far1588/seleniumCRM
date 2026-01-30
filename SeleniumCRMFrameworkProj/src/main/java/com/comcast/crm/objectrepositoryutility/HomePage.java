package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
WebDriver driver;

public HomePage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);
}
@FindBy(linkText="Organizations")
private WebElement orgLink;

@FindBy(linkText="Contacts")
private WebElement contactlink;

@FindBy(linkText="Campaignlink")
private WebElement Campaignlink;

@FindBy(linkText="More")
private WebElement moreLink;

@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
private WebElement adminImg;

@FindBy(linkText="Sign Out")
private WebElement signoutlink;

@FindBy(linkText="Contacts")
private WebElement contactsLink;


public WebElement getAdminImg() {
	return adminImg;
}


public WebElement getSignoutlink() {
	return signoutlink;
}

public WebElement getOrgLink() {
	return orgLink;
}

public WebElement getContactlink() {
	return contactlink;
}

public WebElement getCampaignlink() {
	return Campaignlink;
}

public WebElement getMoreLink() {
	return moreLink;
}
public void navigateToCompaignPage() {
	Actions act=new Actions(driver);
	act.moveToElement(moreLink).perform();
	 Campaignlink.click();
}
	public void logout() {
		Actions act=new Actions(driver);
		act.moveToElement(adminImg).perform();
		signoutlink.click();
	}
}

