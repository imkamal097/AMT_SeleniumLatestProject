package Utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webdiver {
 public static WebDriver dr;
   public static void launch(String url) {
	   dr=new ChromeDriver();
	   dr.get(url);
	   dr.manage().window().maximize();
   }
   
   public static void close() {
	   dr.quit();
   }
} 
