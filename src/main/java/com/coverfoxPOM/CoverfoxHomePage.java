package com.coverfoxPOM;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

public class CoverfoxHomePage {

	//variable=this are only  intrested webelements
	//it is one of the annotation  which is working Same as driver.findElements  method
	
	@FindBy(xpath = "//div[text()='Male']") private WebElement gender;
	
	//constructor
	public CoverfoxHomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	//methods
	public void clickOnGender()
	{
		Reporter.log("clicking on gender",true);
		gender.click();
		}
}


