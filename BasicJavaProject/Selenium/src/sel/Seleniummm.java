package sel;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//import com.sun.tools.javac.util.List;

public class Seleniummm {
	public static void main(String[] args) throws InterruptedException {
		WebDriver dr=new ChromeDriver();
		dr.get("https://www.amazon.in/ref=nav_logo");
		dr.manage().window().maximize();
		dr.findElement(By.id("twotabsearchtextbox")).sendKeys("Iphone");
		Thread.sleep(1000);
		ArrayList<String> l=new ArrayList<String>();
		for(int i=1;i<=10;i++) {
			String s=dr.findElement(By.xpath("//div[@class='left-pane-results-container']/div[@id='sac-suggestion-row-"+i+"']")).getText();
			l.add(s);
			System.out.println(l);
		}
		System.out.println("-----------------------------------------------");
		
//		dr.quit();
		
		
		
		
	}

} 
