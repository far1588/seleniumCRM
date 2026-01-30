package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

public class CreatingNewOrganizationPage
{

	//WebDriverUtility wdu=new WebDriverUtility();
WebDriver driver;
public CreatingNewOrganizationPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy(name="accountname")  
private WebElement orgNameEdt;

@FindBy(linkText="Contacts")
private WebElement contactlink;

public WebElement getContactlink() {
	return contactlink;
}

/**
 * @return the orgphoneEdt
 */

@FindBy(xpath="//select[@name='accounttype']")
private WebElement typeDB;


/**
 * @return the phoneEdt
 */
public WebElement getPhoneEdt() {
	return PhoneEdt;
}
@FindBy(id="phone")
private WebElement PhoneEdt;

public WebElement getTypeDB() {
	return typeDB;
}
@FindBy(xpath="//input[@title='Save [Alt+S]']")
private WebElement saveBtn;

@FindBy(xpath="//select[@name='industry']")
private WebElement industryDB;

public WebElement getIndustryDB() {
	return industryDB;
}

public WebElement getOrgNameEdt() {
	return orgNameEdt;
}

public WebElement getSaveBtn() {
	return saveBtn;
}
public void createOrg(String orgName) {
	orgNameEdt.sendKeys(orgName);
	saveBtn.click();
}
public void createorg(String orgName,String industry) {
	orgNameEdt.sendKeys(orgName);
	Select sel=new Select(industryDB);
	sel.selectByVisibleText(industry);
	saveBtn.click();
}
public void sendOrgName(String orgName,String phoneno) {
	orgNameEdt.sendKeys(orgName);
	PhoneEdt.sendKeys(phoneno);
	saveBtn.click();
	//contactlink.clear();
	
}
public void createIndusANDType(String orgName,String industry,String type) {
	orgNameEdt.sendKeys(orgName);
	Select sel=new Select(industryDB);
	sel.selectByVisibleText(industry);
	Select sel1=new Select(typeDB);
	sel1.selectByValue(type);
	saveBtn.click();
}


}