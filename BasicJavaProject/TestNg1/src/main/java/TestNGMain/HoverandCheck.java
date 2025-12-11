package TestNGMain;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import Utilities.Webdiver;

public class HoverandCheck extends Webdiver{
	public static boolean Hover() throws InterruptedException {
		launch("https://jquery.com/");
		WebElement we=dr.findElement(By.xpath("//section[@id='global-nav']/nav/div/ul[2]/li[5]/a"));
		Actions a=new Actions(dr);
		 a.moveToElement(we).perform();
		 Thread.sleep(2000);
		List<WebElement> l=dr.findElements(By.xpath("//section[@id='global-nav']/nav/div/ul[2]/li[5]/ul/li"));
		 Thread.sleep(2000);
		List<String> list=new ArrayList<>();
		
		for(WebElement w: l) {
			list.add(w.getText());
		} 
		System.out.println(list);
		
		if(list.contains("jQuery Team")) { 
			System.out.println("It contains"); 
			return true; 
		}
		else {
			System.out.println("Not contains");
			return false;
		}
		
		
	}
	public static void main(String[] args) throws InterruptedException {
		//Webdiver.launch("https://jquery.com/");
		Hover();
		
	}

}
