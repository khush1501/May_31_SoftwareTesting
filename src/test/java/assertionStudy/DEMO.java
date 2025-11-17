package assertionStudy;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class DEMO {
  @Test
  public void f() {
	  
	String actual="test";
	String expected="test";

	
//	  if(actual.equals(expected)) {
//		  System.out.println("TC passed"); 
//			
//		}
//	  else {
//		  System.out.println("TC failed");
//	  }
	  //instead of if else use assertion  
	  
	  Assert.assertEquals(actual.toLowerCase(), expected,"TC FAILED ");
	  Reporter.log("TC PASSED", true  );
  }
  
}
	  
	  
  

