package hooks;

import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Reporter;

import com.coverFox.DriverConfig.DriverFactory;
import com.coverFox.Utils.Utility;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks2 {
@Before
public void launchBrowser() throws IOException
{
	DriverFactory.initBrowser(Utility.readDataFromPropertiesFiles("browser"));
}
@After(order = 1)
public void tearDown() throws IOException {
	
	DriverFactory.geDriver().quit();
	Reporter.log("closing browser",true);
}
@After(order=2)
public void takeScreenShot(Scenario scenario)
{
	boolean result = scenario.isFailed();
	if(result)
	{
		byte[] ss = ((TakesScreenshot)DriverFactory.geDriver()).getScreenshotAs(OutputType.BYTES);
		scenario.attach(ss, "image/png", scenario.getName());
		Reporter.log("taking screenshot", true);
		
	}
	
}

}
