package Stepdef;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;

import Utilities.Webdiver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SauceLogin extends Webdiver{
	@Given("Login page is displayed")
	public void login_page_is_displayed() {
	   Webdiver.launch("https://www.saucedemo.com/");
	}
	@When("Enter the username")
	public void enter_the_username() {
	  dr.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
	}
	@When("Enter the password")
	public void enter_the_password() {
	   dr.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
	}
	@When("Click the login button") 
	public void click_the_login_button() {
	   dr.findElement(By.xpath("//input[@id='login-button']")).click();
	}
	@Then("The Product page is displayed")
	public void the_product_page_is_displayed() {
	   String s=dr.findElement(By.xpath("//span[@class='title']")).getText();
	   assertEquals(s,"Products");
	}

}
