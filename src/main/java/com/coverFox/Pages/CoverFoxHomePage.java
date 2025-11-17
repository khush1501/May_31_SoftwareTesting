package com.coverFox.Pages;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoverFoxHomePage {
	// variables-->webElement
	// WebElement getStartedButton =
	// driver.findElement(By.xpath("//button[text()='Get Started']"));
	
	@FindBy(xpath = "//button[text()='Get Started']")private WebElement getStartedButton;

	

	// methods-->

	public CoverFoxHomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void clickOnGetStartedButton() {
		getStartedButton.click();
		System.out.println("clicking on getStartedButton");
	}
	
	
} 
