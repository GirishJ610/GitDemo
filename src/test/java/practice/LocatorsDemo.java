package practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemo {
	public static void main(String[]args) throws Exception 
	
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String url="https://www.demoblaze.com/index.html";
		driver.get(url);
		driver.manage().window().maximize();
		List<WebElement> links =driver.findElements(By.tagName("a"));
		System.out.println("Number of links:"+links.size());
		List<WebElement> images =driver.findElements(By.tagName("img"));
		System.out.println("Number of Images:"+images.size());
		driver.findElement(By.linkText("Laptops")).click();
		driver.findElement(By.partialLinkText("tors")).click();
		
		
		//driver.close();
		
		
		
		
	}

}
