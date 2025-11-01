package TestNG;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertion {
  @Test
  public void f() {
	  System.out.println("Program Started");
	  SoftAssert soft=new SoftAssert();
	  soft.assertTrue(false);
	  System.out.println("Program ended");
  }
}
