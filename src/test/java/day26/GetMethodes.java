package day26;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class GetMethodes {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver=new ChromeDriver();
		
		//get(url):opens the url of the browsers
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		//gerTitle():returns title of the page
		System.out.println(driver.getTitle());
		
		//getCurrentURl():returns URL of the page
		System.out.println(driver.getCurrentUrl());
		
		//getPageSourec():returns source code of the page
		//System.out.println(driver.getPageSource());
		
		//getWindowHandle():returns ID of the single browser window
		
		String windowid=driver.getWindowHandle();
		System.out.println("Window ID:"+windowid);
		
		//getWindownHandles():returns ID of the multiple browser windows
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		Set<String>windowids=driver.getWindowHandles();
		System.out.println(windowids);
		       
		
		
		//driver.quit();
		
		

	}

}
