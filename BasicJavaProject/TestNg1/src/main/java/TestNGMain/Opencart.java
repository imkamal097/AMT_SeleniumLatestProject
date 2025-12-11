package TestNGMain;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Utilities.Webdiver;

public class Opencart extends Webdiver{

	public static long Tonumber() throws InterruptedException {
		
		launch("https://awesomeqa.com/ui/");
		Thread.sleep(4000); 
		WebElement we= dr.findElement(By.xpath("//div[@id='top-links']/ul/li/span"));
		System.out.println(we.getText());
		long i = Long.parseLong(we.getText());
		return i;
		 
		
	}
	


}
