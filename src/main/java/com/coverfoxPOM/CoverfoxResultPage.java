package com.coverfoxPOM;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

public class CoverfoxResultPage {
	
	@FindBy(xpath = "//div[contains(text(),'Health Insurance Plans')]") private WebElement planResult;
	@FindBy(className = "plan-card-container") private List<WebElement> planCards;
	
	
	public  CoverfoxResultPage(WebDriver driver){
		 PageFactory.initElements(driver, this);
	 }
	 
	public void validatePlans() throws InterruptedException
	{
		String cardText=planResult.getText();
		String[] text=cardText.split(" ");
		
		int	cardsInNum=Integer.parseInt(text[0]);
		Thread.sleep(8000);
		
		int matchingPlans=planCards.size();
		
		if(cardsInNum==matchingPlans)
		{
			System.out.println("TC is Pass");
		}
		else
		{
			System.out.println("TC is failed");
			}
	}
	
	//below method added after coverfox using Testng
		public int getPlanNumberFromText()
		{
			Reporter.log("geting plan number from Text", true);
			String cardText=planResult.getText();
			String[] text=cardText.split(" ");
			int	planNum=Integer.parseInt(text[0]);
			return planNum;
		}
		public int  getPlanNumFromPlanCards()
		{
			Reporter.log("geting plan number from  cards", true);
			int planNumFromPlanCard = planCards.size();
			return planNumFromPlanCard;
	}
	
	
	
	
	

}
