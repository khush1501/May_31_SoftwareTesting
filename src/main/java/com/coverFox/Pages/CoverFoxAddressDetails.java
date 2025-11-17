package com.coverFox.Pages;


import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class CoverFoxAddressDetails {
//variables
	@FindBy(className = "mp-input-text")private WebElement pinCodeField;
	@FindBy(id = "want-expert")private WebElement mobNumFeild;
	@FindBy(className = "next-btn")private WebElement continueButton;
	@FindBy(xpath = "//div[contains(text(),'valid pincode')]")private WebElement pincodeErrorMSG;
	@FindBy(xpath = "//div[contains(text(),'valid mobile no. ')]")private WebElement mobNumErrorMSG;

//constructor
	public CoverFoxAddressDetails(WebDriver driver) {

		PageFactory.initElements(driver, this);

	}

	public void enterPincode(String pincode) throws EncryptedDocumentException, IOException {
		pinCodeField.sendKeys(pincode);
		System.out.println("enter valid pincode "+pincode);
	}

	public void enterMobNum(String mobNum) throws EncryptedDocumentException, IOException {

		mobNumFeild.sendKeys(mobNum);
		System.out.println("enter valid mob number "+mobNum);
	}

	public void clickOnContinue() {
		continueButton.click();
		System.out.println("clicking on continue button");
	}
	public String pinCodeErrorMSG() {
		
		return pincodeErrorMSG.getText();
		
		
	}
	public String mobNumErrorMSG() {
		return mobNumErrorMSG.getText();
		
	}
	
}
	