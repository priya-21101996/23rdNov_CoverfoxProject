package com.coverfoxPOM;

import java.nio.channels.SelectableChannel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Reporter;

public class CoverfoxMemberDetailPage {
	
	@FindBy(id = "Age-You") private WebElement dropDownField;
	@FindBy(className = "next-btn") private WebElement nextButton;
	
 public CoverfoxMemberDetailPage(WebDriver driver)
 {
	 PageFactory.initElements(driver, this);
 }
 
 public void handleDropDown(String year)
 {
	 Reporter.log("handling age dropdown", true);
	 Select s=new Select(dropDownField);
	 s.selectByValue(year+"y");
 }
 public void  clickOnNextButtonMemberDetail()
 {
	 Reporter.log("clicking on next button", true);
	 nextButton.click();
 }
}
