package com.coverfoxBase;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Reporter;

import com.coverfox_Utility.Utility;

public class Base {
	
	   protected static WebDriver  driver;
	public void openBrowser() throws IOException
	{
		ChromeOptions opt=new ChromeOptions();
		opt.addArguments("disable-notifications");
		driver=new ChromeDriver();
	//	driver.get("https://www.coverfox.com/");
		driver.get(Utility.readDataFromPropertiesFile("url"));
		driver.manage().window().setSize(new Dimension(1920, 1080));
		//driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(3000));
		Reporter.log("Lauching Browser",true);
	}
	public void closeBrowserWindow()
	{
		driver.quit();
		Reporter.log("Closing  Browser",true);
	}

}
