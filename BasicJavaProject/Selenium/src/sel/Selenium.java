package sel;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver dr=new ChromeDriver();
		dr.get("https://www.amazon.in/ref=nav_logo");
		dr.manage().window().maximize();
		dr.findElement(By.xpath("//div[@class='nav-search-scope nav-sprite']")).click();
		ArrayList<String> l=new ArrayList<String>();
		Thread.sleep(2000);
		for(int i=1;i<=44;i++) {
			String ans=dr.findElement(By.xpath("//select[@class='nav-search-dropdown searchSelect nav-progressive-attrubute nav-progressive-search-dropdown']/option["+i+"]")).getText();
		   System.out.println(ans);
		   l.add(ans);
		}
		System.out.println(l);
	}

}
