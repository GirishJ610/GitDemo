package day23;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSLocators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com");
		driver.manage().window().maximize();    //maximize the browser window
		
		//tag id  tag#id
		//driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("Computers");
		//driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("Computers");   //tag is optional
		
		
		//tag class  tag.classname
		//driver.findElement(By.cssSelector("input.search-box-text"))	.sendKeys("giri");
		//driver.findElement(By.cssSelector(".search-box-text"))	.sendKeys("giri");  //tag is optional
		
		
		
		//tag attribute   tag[attribute='value']
		//driver.findElement(By.cssSelector("input[placeholder='Search store']")).sendKeys("dog");
		//driver.findElement(By.cssSelector("[placeholder='Search store']")).sendKeys("dog");  //tag is optional
		
		//tag class attribute  tag.classname[attribute='value']
		driver.findElement(By.cssSelector("input.search-box-text[name='q']")).sendKeys("asd");
		driver.findElement(By.cssSelector(".search-box-text[name='q']")).sendKeys("asd");
		
			
		
		
		//driver.close();
		
		

	}

}
