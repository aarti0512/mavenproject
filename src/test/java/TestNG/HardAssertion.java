package TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertion {
  @Test
  public void f() {
	  System.out.println("Program Started");
	  boolean actual_result=true;
	  Assert.assertTrue(actual_result,"Assertion Fail");
	  System.out.println("Pgm Ended");
  }
  @Test
  public void f1() {
	  System.out.println("Program Started");
	  boolean actual_result=false;
	  Assert.assertTrue(actual_result,"Assertion Fail");
	  System.out.println("Pgm Ended");
  }
  
  @Test
  public void f2()
  {
	  
	  System.out.println("Pgm started");

	  String s1="Automation";
	  String s2="Automation";
	  String s3="Testing";
	  Assert.assertEquals(s1, s2,"Expected:String Should not be equal");
	  Assert.assertEquals(s3, s2,"Expected:String Should  be equal");
	  System.out.println("Pgm ended");
  }
}
