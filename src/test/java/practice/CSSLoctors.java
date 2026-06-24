package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSLoctors {

	public static void main(String[] args) {
		
		//Lanch Chrome browser
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String url="https://demo.nopcommerce.com/";
		driver.get(url);
		driver.manage().window().maximize();
		
		//tag id  tag#id
		//driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("car");
		//driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("car");//tag name optional
		
		// tag class ===>tag.class
		
		//driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("gandhi");
      	//driver.findElement(By.cssSelector(".search-box-text")).sendKeys("gandhi");
		
		//tag attribute===>tag[attribute="value"]
		
		//driver.findElement(By.cssSelector("input[placeholder=\"Search store\"]")).sendKeys("gaja");
		 //driver.findElement(By.cssSelector("input[placeholder='Search store']")).sendKeys("gjia");
		 //driver.findElement(By.cssSelector("[placeholder='Search store']")).sendKeys("dog");
		
		//tag class attribute===>tag.class[attribute="value"]
		driver.findElement(By.cssSelector(".search-box-text[placeholder='Search store']")).sendKeys("hha");
		
		 
		
		
		
	
	}

}
