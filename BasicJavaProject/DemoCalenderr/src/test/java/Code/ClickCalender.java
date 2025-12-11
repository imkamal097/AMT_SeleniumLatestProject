package Code;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickCalender {
public static void main(String[] args) {
	WebDriver dr=new ChromeDriver();
	dr.manage().window().maximize();
	dr.get("https://www.hyrtutorials.com/p/calendar-practice.html");
	dr.findElement(By.id("first_date_picker")).sendKeys("1/1/2004");
	dr.findElement(By.id("second_date_picker")).sendKeys("1/2/2004");
	dr.findElement(By.id("third_date_picker")).sendKeys("1/3/2004");
	dr.findElement(By.id("fourth_date_picker")).sendKeys("1/4/2004");
	dr.findElement(By.id("fifth_date_picker")).sendKeys("1/5/2004");
	dr.findElement(By.id("sixth_date_picker")).sendKeys("1/6/2004");
}
}
