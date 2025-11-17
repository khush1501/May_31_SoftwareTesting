package assertionStudy;

import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGannotations {
  @Test
  public void resultValidation() {
	  Reporter.log("running result valiation", true);
  }
  @BeforeMethod
  public void provideAddressDefault() {
	  Reporter.log("providing pincode and mobile num", true);
  }
  @AfterMethod
  public void tearDown() {
	  Reporter.log("close browser", true);
  }
  @BeforeClass
  public void provideMemberDetails() {
	  Reporter.log("providing members details", true);
  }
  @BeforeTest
  public void beforeTest() {
	  Reporter.log("before test running", true);
  }
  
  
  @AfterTest
  public void afterTest() {
	  Reporter.log("after test running", true);
  }
  @AfterSuite
  public void aftersuit() {
	  Reporter.log("after suite", true);
  }
  @BeforeSuite
  public void beforersuit() {
	  Reporter.log("before suite", true);
}
  }
