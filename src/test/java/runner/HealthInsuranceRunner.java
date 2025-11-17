package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
    

@CucumberOptions(
		//give feature file path  provide step definations
		features = {
				//"C:\\Users\\DELL\\eclipse-workspace\\coverFox_Testing\\src\\test\\resources\\coverFoxFeatures\\coverFoxHealthInsurance.feature"}
				//"C:\\Users\\DELL\\eclipse-workspace\\coverFox_Testing\\src\\test\\resources\\coverFoxFeatures\\ MultipleScenarios.feature" }
				//"C:\\Users\\DELL\\eclipse-workspace\\coverFox_Testing\\src\\test\\resources\\coverFoxFeatures\\coverFoxMultipleData.feature"}
				//"C:\\Users\\DELL\\eclipse-workspace\\coverFox_Testing\\src\\test\\resources\\coverFoxFeatures\\GmailLoginDataTable.feature"}
	       //  "C:\\Users\\DELL\\eclipse-workspace\\coverFox_Testing\\src\\test\\resources\\coverFoxFeatures\\GmailLoginDataTable.feature"}	
				"C:\\Users\\DELL\\eclipse-workspace\\coverFox_Testing\\src\\test\\resources\\coverFoxFeatures\\coverFoxHealthInsurance.feature"}
		 //provide step defination
		 ,glue={"stepDefinations","hooks"},
				 //for more details use plugin
				 plugin = {"pretty","html:target/cucumber-reports/reports.html"},
				 //for report use publish
				 publish = true,
				// tags="@login or @payment",
				 dryRun=false
	


		) 

//runner class must extend AbstractTestNGCucumberTests
public class HealthInsuranceRunner extends AbstractTestNGCucumberTests{
//rightClick this class and run as testNG
}
