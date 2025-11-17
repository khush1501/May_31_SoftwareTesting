package stepDefinations;



import java.util.List;
import java.util.Map;

import org.testng.Reporter;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Gmail {

	@Given("I am on login page")
	public void i_am_on_login_page() {
		Reporter.log("I am on login page", true);

	}

	@When("I provide details and click on login page")
	public void i_provide_details_and_click_on_login_page(io.cucumber.datatable.DataTable dataTable) {
		// Write code here that turns the phrase above into concrete actions
		// For automatic transformation, change DataTable to one of
		// E, List<E>, List<List<E>>, List<Map<K,V>>, Map<K,V> or
		// Map<K, List<V>>. E,K,V must be a String, Integer, Float,
		// Double, Byte, Short, Long, BigInteger or BigDecimal.
		//
		// For other transformations you can register a DataTableType.

		// reading table using List
		List<List<String>> testData = dataTable.asLists();
		List<String> user1 = testData.get(0);
		String userName1 = user1.get(0);// getting user1's userName
		String password1 = user1.get(1);// getting user1's passsword
		String msg1 = user1.get(2);// getting user1's msg
		Reporter.log(userName1, true);
		Reporter.log(password1, true);
		Reporter.log(msg1, true);

		List<Map<String, String>> testMapData = dataTable.asMaps();
		System.out.println("=======================================");
		System.out.println(testMapData.get(1).get("userName"));
		System.out.println("========================================");
	}

	@Then("I should navigate to Inbox")
	public void i_should_navigate_to_inbox() {
		// Write code here that turns the phrase above into concrete actions
		Reporter.log("I should navigate to Inbox", true);
	}

}
