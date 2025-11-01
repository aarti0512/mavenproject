package TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionMethods {
  @Test
  public void assertExample() {
	  Assert.assertEquals("Auto", "ABC","Strings are not match");
	  
	  Assert.assertNotEquals("Auto", "Auto","Value should not be equal");
	  
	  Assert.assertTrue(10>5,"Condition should be true");
	  
	  Assert.assertFalse(100<20,"Condition should be false");
	  
	  String name=null;
	  Assert.assertNull(name,"String sholud be Null");
	  
	  Assert.assertNotNull(name,"String should not be null" );
	  
	  String s1="Auto";
	  String s2="mate";
	  Assert.assertSame(s1, s2,"Strings are not same");
	  
	  String s3="Auto";
	  String s4="Auto";
	  Assert.assertNotSame(s3, s4,"Strings are same");
	  
	  Assert.fail("Tests are failiing");
	  
	  
	  
  }
}
