package com.coverfox_Utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.testng.Reporter;
import org.testng.internal.invokers.AbstractParallelWorker.Arguments;

public class Utility {
	
	//Excel sheet Reading Code To Read Test Data
	public static String readDataFromexcel(String SheetName, int row,int cell) throws EncryptedDocumentException, IOException
	{
		//FileInputStream myfile = new FileInputStream("D:\\excel\\CoverfoxTestData.xlsx");
		//C:\Users\Shree\eclipse-workspace\Coverfox_usingTestng_TestNgStudy\TestData\CoverfoxTestData.xlsx
		FileInputStream myfile = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\resources\\TestData\\CoverfoxTestData.xlsx");
		 Sheet mySheet = WorkbookFactory.create(myfile).getSheet(SheetName);
		String data = mySheet.getRow(row).getCell(cell).getStringCellValue();
		Reporter.log("reading Data From Excel",true);
		return data;
		
	}
	//screenshot
	public static void takeScreenshot(WebDriver driver,String screenshotname) throws IOException
	{
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File dest=new File(System.getProperty("user.dir")+"\\screenshot"+screenshotname+".png");
		FileHandler.copy(src, dest);
		Reporter.log("Taking Screenshot"+dest,true);
	}
	//scroll into view
	public static void scrolling(WebDriver driver,WebElement element) {
		  JavascriptExecutor js=(JavascriptExecutor)driver;
		  js.executeScript("arguments[0].scrollIntoView(true)", element);
		  Reporter.log("Scrolling into view",true);
	}
	//reading data from Properties file
	public static String readDataFromPropertiesFile(String key) throws IOException
	{
		Properties prop=new Properties();
		FileInputStream myfile=new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\resources\\TestData\\coverFox.properties");
	//C:\Users\Shree\eclipse-workspace\Coverfox_usingTestng_TestNgStudy\coverFox.properties
		prop.load(myfile);
		String value = prop.getProperty(key);
		//Reporter.log("Reading data from Properties File", true);
		Reporter.log("Reading "+key+"  from properties file", true);
		return value;
		} 
	
	public void implicitWait(WebDriver driver, int timeInMilisec)
	{
		Reporter.log("waiting for"+timeInMilisec,true);
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(timeInMilisec)); 
	}

}
