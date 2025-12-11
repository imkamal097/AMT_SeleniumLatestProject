package TestNG11;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import TestNGMain.HoverandCheck;
import TestNGMain.Opencart;
import TestNGMain.checkbox;
import TestNGMain.draganddrop;
import TestNGMain.reddifAlert;
import Utilities.Webdiver;

public class NewTest {
	
	public long n;
	
	@Test(priority = 3)
	public void Actual() throws InterruptedException {
		long number=Opencart.Tonumber();
		n=number;
		
	}
	@Test(priority = 2)
	public void Hoverrr() throws InterruptedException {
		assertEquals(true,HoverandCheck.Hover());
	}
	
	
	@Test(priority = 1)
	public void alertt() throws InterruptedException {
		assertEquals("Please enter your password",reddifAlert.popup());
	}
@Test(priority = 4)
  public void f() { 
	  long expec=123456789;
	  assertEquals(n,expec);
	  
  }
@Test(priority = 5)
public void f1() {
	assertEquals(true,draganddrop.drag());
}

@Test(priority = 6)
public void newe() {
	boolean array[]= {true,true,true,true};
	assertEquals(checkbox.box(),array);
	}
@AfterMethod
public void close() {
	Webdiver.close();
}
}
