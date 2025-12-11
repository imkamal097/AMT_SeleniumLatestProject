package TestNGMain;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import Utilities.Webdiver;

public class Keyboard extends Webdiver{

	public static void keyboard123() throws InterruptedException {
		
		Thread.sleep(1000);
		dr.findElement(By.xpath("//div[@id='top-links']/ul/li[@class='dropdown']/a/span[1]")).click();
		Thread.sleep(2000);
		//String str=dr.findElement(By.xpath("//div[@id='top-links']/ul/li[@class='dropdown']/a/span[1]")).getText();
	
		dr.findElement(By.xpath("//ul[@class='dropdown-menu dropdown-menu-right']/li[2]/a")).click();
		
		//System.out.println(dr.findElement(By.xpath("//ul[@class='dropdown-menu dropdown-menu-right']/li[2]/a")).getText());
		///dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));  //implicit wait
		
		dr.navigate().back();
		Thread.sleep(3000);
		dr.navigate().forward();
		Thread.sleep(3000);
		dr.findElement(By.xpath("//input[@type='text' and @name='email']")).sendKeys("Nachiyappa");
		
		
		Actions a=new Actions(dr);
		a.keyDown(Keys.TAB).sendKeys("password").perform();
		a.keyDown(Keys.TAB).perform();
		a.keyDown(Keys.TAB).perform();
		Thread.sleep(2000);
		a.keyDown(Keys.RETURN).perform();
		
	
		
		
		
	}
	
	public static void main(String[] args) throws InterruptedException  {
		// TODO Auto-generated method stub
		Webdiver.launch("https://awesomeqa.com/ui/");
         keyboard123();
	}

}
