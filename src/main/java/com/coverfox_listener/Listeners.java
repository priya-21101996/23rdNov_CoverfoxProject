package com.coverfox_listener;

import java.io.IOException;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.coverfoxBase.Base;
import com.coverfox_Utility.Utility;

public class Listeners  extends Base implements ITestListener {

	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("Test case"+result.getName()+"  is success", true);
	}
	
	@Override
	public void onTestFailure(ITestResult result) {
		
		Reporter.log("Test Case"+result.getName()+" is Failed", true);
		try {
			Utility.takeScreenshot(driver,result.getName()+"_FailedScreenshot");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
