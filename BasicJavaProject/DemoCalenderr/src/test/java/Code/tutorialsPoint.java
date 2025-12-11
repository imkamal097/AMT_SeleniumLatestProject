package Code;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class tutorialsPoint {
public static void main(String[] args) throws InterruptedException {
	WebDriver dr=new ChromeDriver();
	dr.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
	dr.manage().window().maximize();
	dr.findElement(By.xpath("//input[@id='name']")).sendKeys("Kamal");
	Thread.sleep(2000);
	dr.findElement(By.xpath("//input[@id='email']")).sendKeys("kamak2004@gmail.com");
	dr.findElement(By.xpath("//input[@id='gender']")).click();
	dr.findElement(By.xpath("//input[@name='mobile']")).sendKeys("123456789");
	dr.findElement(By.xpath("//input[@id='dob']")).sendKeys("1/1/2009");
	dr.findElement(By.xpath("//input[@name='subjects']")).sendKeys("subject");
	dr.findElement(By.xpath("//input[@id='hobbies']")).click();
	dr.findElement(By.xpath("//textarea[@id='picture']")).sendKeys("address 1,addrss2 , address3");
	
	
}
}
