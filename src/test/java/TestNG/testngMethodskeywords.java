package TestNG;

import org.testng.annotations.Test;

public class testngMethodskeywords {
  
	@Test(invocationCount = 5)   //Invocationcount-Method1 
  public void test1() {
	  System.out.println("Test Case 1 Pass");
  }
 
  @Test(enabled = true) // it will execute method 
  public void test2()
  {
	  System.out.println("Test case 2 pass");
  }
 
  @Test(enabled = false) //it will not execute method
  
  public void test3()
  {
	  System.out.println("Test case 3 pass");
  }
  
  @Test(dependsOnMethods = "test1")
  public void test4()
  {
	  System.out.println("Test case 4 pass");
	  
  }
  
  @Test(dependsOnMethods = "test4")
  public void test5()
  {
	  System.out.println("Test case 5 pass");
	  
  }
  
  @Test(timeOut=2000)
  public void test6()
  {
	  System.out.println("Test case 6 pass : This is timeout Method");
	  
  }
}
