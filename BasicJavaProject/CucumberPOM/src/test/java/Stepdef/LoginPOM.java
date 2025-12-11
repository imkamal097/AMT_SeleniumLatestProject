package Stepdef;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;

import PageObjectModel.ByLoginPOM;
import Utilities.DriverFactory1;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginPOM{
	DriverFactory1 dr=new DriverFactory1();
	ByLoginPOM df=new ByLoginPOM(dr.getDriver());
//	ProductPOM pp=new ProductPOM(dr.getDriver());
	
	
	@Given("Login page is displayed")
	public void login_page_is_displayed() {
		df.launch();
	}

	@When("Enter the username")
	public void enter_the_username() {
		df.enter_name("problem_user");
	}

	@When("Enter the password")
	public void enter_the_password() {
		df.enter_pwd("secret_sauce");
	}

	@When("Click the login button")
	public void click_the_login_button() {
		df.click_login();
	}

	@Then("The Product page is displayed")
	public void the_product_page_is_displayed() {
//		String s=pp.get_title();
		   assertEquals(DriverFactory1.getTit(),"Swag Labs");
	}
	
}
