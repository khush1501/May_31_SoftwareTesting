package assertionStudy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Keywords {
//  @Test(invocationCount = 3)//this value not in fraction,negative and zero
//  void f() {
//	  WebDriver driver=new ChromeDriver();
//	  driver.get("https://www.coverfox.com/");
//  }
  
	@Test

	public void b() {
		Reporter.log("b test", true);
	}

	@Test(priority = -1)

	public void c() {
		Reporter.log("c test", true);
	}

	@Test

	public void a() {
		Reporter.log("a test", true);
	}

}
