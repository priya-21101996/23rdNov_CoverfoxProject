package com.coverfox_Test;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.coverfoxBase.Base;
import com.coverfoxPOM.CoverfoxAddressdetailPage;
import com.coverfoxPOM.CoverfoxHealthPlanPage;
import com.coverfoxPOM.CoverfoxHomePage;
import com.coverfoxPOM.CoverfoxMemberDetailPage;
import com.coverfoxPOM.CoverfoxResultPage;
import com.coverfox_Utility.Utility;

import net.bytebuddy.utility.RandomString;
 
public class Coverfox_Using_testng extends Base {
	public static Logger logger;
	Sheet mySheet;
	CoverfoxHomePage coverfoxHomePage;
	CoverfoxMemberDetailPage coverfoxMemberDetailPage;
	CoverfoxAddressdetailPage coverfoxAddressdetailPage;
	CoverfoxHealthPlanPage  coverfoxHealthPlanPage ;
	CoverfoxResultPage coverfoxResultPage;
	
	@BeforeClass
	public void launchBrowser() throws EncryptedDocumentException, IOException
	{
		logger= Logger.getLogger("23rdNovLogCoverfox");
		  PropertyConfigurator.configure("log4j.properties");
		  logger.info("Hello");
		 openBrowser(); 
		 logger.warn("opening browser");
		 coverfoxHomePage=new CoverfoxHomePage(driver);
		 coverfoxMemberDetailPage=new CoverfoxMemberDetailPage(driver);
		 coverfoxAddressdetailPage=new CoverfoxAddressdetailPage(driver);
		 coverfoxHealthPlanPage=new CoverfoxHealthPlanPage(driver);
		 coverfoxResultPage=new CoverfoxResultPage(driver);
}
	@BeforeMethod
	public void coverfoxPrecondition() throws InterruptedException, EncryptedDocumentException, IOException
{
		coverfoxHomePage.clickOnGender();
		logger.error("Clicking on Gender");
		coverfoxHealthPlanPage.clickOnNextButtonHealthPlanPage();
		logger.info("Clicking on next  button");
		coverfoxMemberDetailPage.handleDropDown(Utility.readDataFromexcel("Sheet1", 1, 0));
		logger.info("handling Age dro p down");
		coverfoxMemberDetailPage.clickOnNextButtonMemberDetail();
		logger.info("clicking on member detail next button");
		coverfoxAddressdetailPage.enterPinNum(Utility.readDataFromexcel("Sheet1", 1, 1));
		logger.info("Enter pin number");
		coverfoxAddressdetailPage.enterMobileNum(Utility.readDataFromexcel("Sheet1", 1, 2));
		logger.info("Enter mobile number");
		coverfoxAddressdetailPage.ClickOnContinueButton();
		logger.info(" Click on continue Button ");
		Thread.sleep(5000);
	}
	
	@Test
	public void validateCoverFoxPlans() throws IOException
	{
		
		logger= Logger.getLogger("My_New_log");
		  PropertyConfigurator.configure("log4j.properties");
		  logger.info("Welcome to coverfox testing");

		//Assert.fail();
		int planNumFromText = coverfoxResultPage.getPlanNumberFromText();
		int planNumFromCards = coverfoxResultPage.getPlanNumFromPlanCards();
		logger.info("Validating coverfox plans");
		
		Assert.assertEquals(planNumFromText, planNumFromCards,"Test Case Fail Number Are Not Equal ");
		Reporter.log("Plan Number Are Matching Tc is passesd", true);
		
//		String random = RandomString.make(3);
//		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//		File dest=new File("D:\\excel\\Screenshot\\coverfoxSS"+random+".png");
//		org.openqa.selenium.io.FileHandler.copy(src, dest);
		
		Utility.takeScreenshot(driver, "ScreenshotCoverfox");
	}
	@AfterClass
	public void closeBrowser() throws InterruptedException
	{
		logger.info("Closing Browser");
		closeBrowserWindow(); 
	}
	
	

}
