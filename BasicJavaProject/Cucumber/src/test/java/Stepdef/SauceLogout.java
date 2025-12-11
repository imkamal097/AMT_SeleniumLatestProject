package Stepdef;

import static org.testng.Assert.assertEquals;

import javax.swing.text.Utilities;

import org.openqa.selenium.By;

import Utilities.Webdiver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SauceLogout extends Webdiver{
	@Given("it is in home page")
	public void it_is_in_home_page() {
		 String s=dr.findElement(By.xpath("//span[@class='title']")).getText();
		   assertEquals(s,"Products");
	}

	@When("Click the left sidebar")
	public void click_the_left_sidebar() {
	    dr.findElement(By.id("react-burger-menu-btn")).click();;
	}

	@When("click the logout otpion")
	public void click_the_logout_otpion() throws InterruptedException {
		Thread.sleep(2000);
	   dr.findElement(By.xpath("//div[@class='bm-menu-wrap']/div/nav/a[3]")).click();
	}

	@Then("login page is displayed")
	public void login_page_is_displayed() {
	    String str=dr.findElement(By.className("login_logo")).getText();
	    assertEquals(str,"Swag Labs");
	}
}
