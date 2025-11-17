package stepDefinations;

import static org.testng.Assert.fail;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import com.coverFox.DriverConfig.DriverFactory;
import com.coverFox.Pages.CoverFoxAddressDetails;
import com.coverFox.Pages.CoverFoxHealthPlanPage;
import com.coverFox.Pages.CoverFoxHomePage;
import com.coverFox.Pages.CoverFoxMembersDetailsPage;
import com.coverFox.Pages.CoverFoxResultPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HealthInsurance {
	
	CoverFoxHomePage coverFoxHomePage=new CoverFoxHomePage(DriverFactory.geDriver());
	CoverFoxHealthPlanPage coverFoxHealthPlanPage=new CoverFoxHealthPlanPage(DriverFactory.geDriver());
	CoverFoxMembersDetailsPage coverFoxMembersDetailsPage=new CoverFoxMembersDetailsPage(DriverFactory.geDriver());
	CoverFoxAddressDetails coverFoxAddressDetails=new CoverFoxAddressDetails(DriverFactory.geDriver());
	CoverFoxResultPage coverFoxResultPage=new CoverFoxResultPage(DriverFactory.geDriver());
	SoftAssert softAssert=new SoftAssert();
	
	@Given("I am on home page")
	public void i_am_on_home_page() throws InterruptedException {
		Thread.sleep(4000);
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("I am on home page");
	}

	@When("I click on get started button")
	public void i_click_on_get_started_button() throws InterruptedException {
		Thread.sleep(4000);
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("I click on get started button");
	    coverFoxHomePage.clickOnGetStartedButton();
	}

	@When("I click on next page")
	public void i_click_on_next_page() throws InterruptedException {
		Thread.sleep(4000);
	    // Write code here that turns the phrase above into concrete actions
	   System.out.println("I click on next page");
	   coverFoxHealthPlanPage.clickOnNextButton();
	 //  Assert.fail();
	}

	@When("I provide age as and click on continue button")
	public void i_provide_age_and_click_on_continue_button(String age) throws EncryptedDocumentException, IOException, InterruptedException {
		Thread.sleep(4000);
	    // Write code here that turns the phrase above into concrete actions
	   System.out.println("I provide age and click on continue button");
	  	}

	@When("I provide age as {string} and click on next button")
	public void i_provide_age_as_and_click_on_next_button(String age) throws InterruptedException, EncryptedDocumentException, IOException {
		Thread.sleep(7000);
		
	    // Write code here that turns the phrase above into concrete actions
	   System.out.println("I provide age as "+age+" and click on next button");
	   coverFoxMembersDetailsPage.handleAgeDropDown(age);
	   coverFoxMembersDetailsPage.clickOnNextButton();
	   
	}

	@When("I provide pincode as {string},mobNum as {string} and click on continue button")
	public void i_provide_pincode_as_mob_num_as_and_click_on_continue_button(String pincode, String mobNum) throws EncryptedDocumentException, IOException, InterruptedException {
		Thread.sleep(6000);
	    // Write code here that turns the phrase above into concrete actions
	   System.out.println("I provide pincode as "+pincode+",mobNum as "+mobNum+" and click on continue button");
	   coverFoxAddressDetails.enterPincode(pincode);
	   coverFoxAddressDetails.enterMobNum(mobNum);
	   coverFoxAddressDetails.clickOnContinue();
	   
	   
	}

	@Then("matching Health insurance Plans should be displayed as {string}")
	 // Write code here that turns the phrase above into concrete actions
	public void matching_health_insurance_plans_should_be_displayed_as(String expresults) throws InterruptedException {
    Thread.sleep(6000);
    System.out.println("matching Health insurance Plans should be displayed as " +expresults);
    String actualResult = coverFoxResultPage.getMatchingResultNumber();
//    if (results.equals(actualResult)) {
//		System.out.println("matching result plans,Tc passed");
//	}else  {
//		System.out.println("matching result plans,Tc failed");
	//}
    Assert.assertEquals(actualResult, expresults);
	}
	@When("I click on continue button")
	public void i_click_on_continue_button() throws InterruptedException {
		Thread.sleep(4000);
	    // Write code here that turns the phrase above into concrete actions
	   System.out.println("I click on continue button");
	   coverFoxAddressDetails.clickOnContinue();
	}

	@Then("validiate the error message")
	public void validiate_the_error_message() throws InterruptedException {
		Thread.sleep(6000);
	    // Write code here that turns the phrase above into concrete actions
	   String actualpinErrorMsg = coverFoxAddressDetails.pinCodeErrorMSG();
	   String actualmobNUMerrorMsg = coverFoxAddressDetails.mobNumErrorMSG();
	   Reporter.log("pincode error message is: "+ actualpinErrorMsg,  true);
	   Reporter.log("Mobile number error message is " + actualmobNUMerrorMsg);
	   String expErrorMsgMob = "Please enter a valid pincode";
	   String expErrorMsgPin = "Please enter a valid mobile no.";
	   Reporter.log("pin error message validation is completed", true);
	   softAssert.assertEquals(actualpinErrorMsg, expErrorMsgMob);
	   Reporter.log("Mobile number error message validation is completed", true);
	   softAssert.assertAll();
	}

}