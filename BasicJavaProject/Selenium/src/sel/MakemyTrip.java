package sel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MakemyTrip {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver dr=new ChromeDriver();
		dr.get("https://www.makemytrip.com/");
		dr.manage().window().maximize();
		Thread.sleep(5000);
		dr.findElement(By.xpath("//span[@data-cy='closeModal']")).click();
		//Thread.sleep(1000);
		dr.findElement(By.xpath("//img[@alt='minimize']")).click();
		Thread.sleep(5000);
		//dr.findElement(By.xpath("//*[@id=\"SW\"]/div[1]/div[2]/div/div/nav/ul/li[1]/span/a")).click();
		dr.findElement(By.id("fromCity")).sendKeys("Pune");

		Thread.sleep(2000);
		dr.findElement(By.xpath("//ul[@role='listbox']/li[1]")).click();
		
		dr.findElement(By.id("toCity")).sendKeys("Coimbatore");
		Thread.sleep(2000);
		dr.findElement(By.xpath("//ul[@role='listbox']/li[1]")).click();
		//dr.quit();
		dr.findElement(By.xpath("//div[@class='DayPicker-Day' and aria-label='Mon Dec 29 2025']")).click();
		
	}

}
