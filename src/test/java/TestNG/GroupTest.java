package TestNG;

import org.testng.annotations.Test;

public class GroupTest {
  @Test(groups = "Smoke")
  public void A() {
	  System.out.println("Smoke A");
  }
  
  @Test(groups = "Smoke")
  public void B() {
	  System.out.println("Smoke B");
  }
  
  @Test(groups = "Regression")
  public void C() {
	  System.out.println("Regression C");
  }
  @Test(groups = "Smoke")
  public void D() {
	  System.out.println("Smoke D");
  }
  @Test(groups = "Regression")
  public void E() {
	  System.out.println("Regression E");
  }
}
