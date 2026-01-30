package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

public class LoginPage extends WebDriverUtility {//rule:1
WebDriver driver;
//rule:2
public LoginPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy(name="user_name")
private WebElement usernameEdt;
//rule:3
@FindBy(name="user_password")
private WebElement passwordEdt;
@FindBy(id="SubmitButton")
private WebElement loginbtn;
//rule:4
public WebElement getUsernameEdt() {
	return usernameEdt;
}

public WebElement getPasswordEdt() {
	return passwordEdt;
}

public WebElement getLoginbtn() {
	return loginbtn;
}
//rule:5

public void loginToapp(String Url,String username, String password) {
	//Advantage no need to create object, u can directly call the method name
	waitForPageToLoad(driver);
	driver.get(Url);
	usernameEdt.sendKeys(username);
	passwordEdt.sendKeys(password);
	loginbtn.click();
}
}
