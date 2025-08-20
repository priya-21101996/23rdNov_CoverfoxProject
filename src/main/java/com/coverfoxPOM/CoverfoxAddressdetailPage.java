package com.coverfoxPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

public class CoverfoxAddressdetailPage {

	@FindBy(className = "mp-input-text") private WebElement pinCodeField;
	@FindBy(id = "want-expert") private WebElement mobileNumber;
	@FindBy(className = "next-btn") private WebElement continueButton;
	
	public CoverfoxAddressdetailPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	public void enterPinNum(String pincode)
	{
		Reporter.log("Entering Pin Number", true);
		pinCodeField.sendKeys(pincode);
	}
	public void enterMobileNum(String mobileNum)
	{ 
		Reporter.log("Entering Mobile Number", true);
		mobileNumber.sendKeys(mobileNum);
	}
	public void ClickOnContinueButton()
	{
		Reporter.log("Clicking on Continue Button ", true);
		continueButton.click();
	}
	
}
