package assertionStudy;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Demo3 {
//  @Test
//  public void c() {
//	  
//	  String a="Test";
//	  String b="Test";
//	  Assert.assertEquals(a, b,"a and b are not equal TC failed");
//	  
  
 
////	@Test
////	public void b() {
////
////		String a = "Test1";
////		String b = "Test";
////		Assert.assertNotEquals(a, b, "a and b are equal TC passed");
////	}
////	@Test
//// public void d() {
////  
////	 boolean result=true;
////	 Assert.assertTrue(result,"result is false,TC failed");
////	 
////	  
////}
////	
////	@Test
////	 public void e() {
////	  
////		 boolean result=true;
////		 Assert.assertFalse(result,"result is true,TC failed");
////		 
////	}	
////	@Test
////	 public void f() {
////	  
////		 String url="https://www.coverfox.com/";
////		 Assert.assertNotNull(url,"url  is false,TC failed");
////		 
////		
////	 
////}
//	@Test
//	 public void g() {
//	  
//		 Assert.fail();
//	}	
	//@Test
//	 public void i() {
//	  
//		 String url=null;
//		 Assert.assertNull(url, "url is null,TC failed");
//		 String a="khush";
//		 String b="khush";
//		 Assert.assertEquals(a, b, "a and b are not equal TC failed");
//	}
		 SoftAssert softassert=new SoftAssert();
		 @Test
		 public void i() {
			  
			 String url=null;
			 softassert.assertNotNull(url);
			 String a="khush";
			 String b="khush";
			 softassert.assertEquals(a, b);
			 softassert.assertAll();
}
}
