package stepDefinations;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MultipleData {
	@When("I provide {string} and click on next button")
	public void i_provide_and_click_on_next_button(String age) {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("I provide "+age+" and click on next button");

	    	}

	@Then("matching Health insurance Plans should be displayed {string}")
	public void matching_health_insurance_plans_should_be_displayed(String result) {
	    // Write code here that turns the phrase above into concrete actions
	   System.out.println("matching Health insurance Plans should be displayed "+result+"");
	}


}
