package PageObjectModel;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ByLoginPOM {
	 WebDriver dr;
	 
	 @FindBy(xpath ="//input[@id='user-name']")
	  WebElement uname;
	 
	 @FindBy(xpath = "//input[@id='password']")
	 WebElement pword;
	 
	 @FindBy(xpath = "//input[@id='login-button']")
	 WebElement btn;
	 
	 
	
	public ByLoginPOM(WebDriver dr) {
		super();
		this.dr = dr;
		PageFactory.initElements(dr,this);
	}
	 
	public void enter_name(String str)
	{
		uname.sendKeys(str);
	}
	
	public void enter_pwd(String str)
	{
		pword.sendKeys(str);
	}
	
	public void click_login()
	{
		btn.click();
	}

	public void launch() {
		dr.get("https://www.saucedemo.com/");
		 dr.manage().window().maximize();
		
	}

}
