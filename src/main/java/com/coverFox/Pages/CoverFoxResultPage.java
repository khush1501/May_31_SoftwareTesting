package com.coverFox.Pages;

import java.sql.Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoverFoxResultPage {
   
	//variables-->webElement
	
	@FindBy(xpath = "//div[contains(text(),'Health Insurance Plans')]")private WebElement matchingResult;
	
	

	// methods

	public CoverFoxResultPage(WebDriver driver) {

		PageFactory.initElements(driver, this);

	}

	public String getMatchingResultNumber()

	{
		String result = matchingResult.getText();
		System.out.println("fetching matching result");
		String[] temp = result.split(" ");
		String finalresult = temp[0];
		return finalresult;
	}

}
