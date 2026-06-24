package practice;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathDemo {
	public static void main(String[]args)
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String url="https://kppp.karnataka.gov.in/#/portal/portal-home";
		driver.get(url);
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//*[text()='English ']")).click();
		boolean status=driver.findElement(By.xpath("//*[text()='Live Tenders']")).isDisplayed();
		System.out.println(status);
		String text=driver.findElement(By.xpath("//*[text()='Live Tenders']")).getText();
		System.out.println(text);
		//driver.findElement(By.xpath("//*[text()='Live Tenders']")).click();
		driver.findElement(By.id("loginButton")).click();
		Set<String> s=driver.getWindowHandles();
		Iterator<String> i=s.iterator();
		String p=i.next();
		String c=i.next();
		driver.switchTo().window(c);
		driver.findElement(By.id("username")).sendKeys("admin");
		driver.findElement(By.id("password")).sendKeys("admin@123");
		driver.findElement(By.name("login")).click();
		driver.switchTo().window(p);
		
		
	}

}
	