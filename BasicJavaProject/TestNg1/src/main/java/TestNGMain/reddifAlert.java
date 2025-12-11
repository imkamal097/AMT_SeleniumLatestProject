package TestNGMain;

import javax.swing.text.Utilities;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;

import Utilities.Webdiver;

public class reddifAlert extends Webdiver{
	
	public static String popup() throws InterruptedException { 
	   //dr.get(By.xpath("https://mail.rediff.com/cgi-bin/login.cgi"));
		launch("https://mail.rediff.com/cgi-bin/login.cgi");
	   dr.findElement(By.className("email-input")).sendKeys("Nachiyappa");
	   Thread.sleep(2000);
	   dr.findElement(By.className("signin-btn")).click();
	   Alert al=dr.switchTo().alert(); 
	  String str=al.getText();
	  
	   al.accept();
       dr.findElement(By.id("password")).sendKeys("moothon");
	   dr.findElement(By.className("signin-btn")).click();
	   return str;
	} 

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
//      Webdiver.launch("https://mail.rediff.com/cgi-bin/login.cgi");
      popup();
	}

}
