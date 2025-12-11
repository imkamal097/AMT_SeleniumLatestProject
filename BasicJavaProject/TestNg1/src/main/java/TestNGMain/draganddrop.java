package TestNGMain;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import Utilities.Webdiver;

public class draganddrop extends Webdiver{
	public static boolean drag() { 
		launch("https://jqueryui.com/droppable/");
		dr.switchTo().frame(0);
		WebElement we=dr.findElement(By.id("draggable"));
		WebElement we1=dr.findElement(By.id("droppable"));  
		Actions a=new Actions(dr);
		a.dragAndDrop(we, we1).perform();
		String str=dr.findElement(By.xpath("//div[@id='droppable']/p")).getText();
		System.out.println(str); 
		if(str.equals("Dropped!")) {
			System.out.println("Hiiiii");
			return true;
		}
		else { 
			return false;
		}
	}
	public static void main(String[] args) {
		//Webdiver.launch("https://jqueryui.com/droppable/");
		drag();
		
	}

}
