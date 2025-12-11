package TestNGMain;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Utilities.Webdiver;

public class checkbox extends Webdiver{
	public static boolean[] box() { 
		boolean arr[]=new boolean[4];
		launch("https://jqueryui.com/checkboxradio/");
		dr.switchTo().frame(0);
		WebElement we=dr.findElement(By.xpath("//label[@for='radio-1']/span[1]"));
		we.click();
		WebElement we1=dr.findElement(By.xpath("//fieldset[2]/label[3]"));
		we1.click();
		WebElement we2=dr.findElement(By.xpath("//fieldset[2]/label[4]"));
		we2.click();
		WebElement we3=dr.findElement(By.xpath("//fieldset[3]/label[3]"));
		we3.click();
		arr[0] = we.isEnabled();
		arr[1]=we1.isEnabled();
		arr[2]=we2.isEnabled();
		arr[3]=we3.isEnabled();
		return arr;
	}

	public static void main(String[] args) {
		//Webdiver.launch("https://jqueryui.com/checkboxradio/");
		box();
		
        
	}

}
