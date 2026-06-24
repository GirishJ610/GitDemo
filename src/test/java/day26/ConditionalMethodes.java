package day26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class ConditionalMethodes {

	public static void main(String[] args) 
	{
		WebDriver driver =new EdgeDriver();
		driver.get("https://demo.nopcommerce.com/register");
		driver.manage().window().maximize();
		
		//isDisplayed()
	WebElement logo=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
	System.out.println("Status of Logo is:"+logo.isDisplayed());  //tru
	
		
		
		
		//isEnabled()
		
		
		//isSelected()
		
		

	}

}
