package day1;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;


public class Selenium {

	public static void main(String[] args) throws InterruptedException 
	{
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		//WebDriver driver=new EdgeDriver();
		driver.get("https://www.selenium.dev/selenium/web/alerts.html#");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5))	;
		//driver.findElement(By.id("double-prompt")).click();
		driver.findElement(By.id("confirm")).click();
		Thread.sleep(2500);
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(6));
		Alert alert=wait.until(ExpectedConditions.alertIsPresent());
	   System.out.println(alert.getText());
	   Assert.assertEquals(true, "Are you sure?");
		
		
		
	}

}
