package Utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.FindBy;

public class DriverFactory1 {
 public static WebDriver dr;
   public static WebDriver getDriver() {
	 if(dr == null) {
		 
		 dr=new EdgeDriver();
		
	 }
	 return dr;
   }
public static String getTit() {
	return dr.getTitle();
}

} 
