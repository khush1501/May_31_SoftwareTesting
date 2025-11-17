package assertionStudy;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class TimeoutKeyword {
//  @Test(timeOut = 3000)
//  public void login() throws InterruptedException {
//	  Thread.sleep(2000);
//	  Reporter.log("login test", true);
 
//	@Test()
//	public void logout() {
//
//		Reporter.log("login test", true);
//	}
//
//	@Test(dependsOnMethods = "logout")
//	public void apayment() {
//
//		Reporter.log("payment test", true);
//	}
	@Test(dependsOnMethods = {"b","a"})
	public void c() {
		Reporter.log("c test", true);
	}
	@Test(dependsOnMethods = "b")
	public void a() {
		Reporter.log("a test", true);
	}
	
	
	@Test
	public void b() {
		Reporter.log("b test", true);
	}
}
