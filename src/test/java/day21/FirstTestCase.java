package day21;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class FirstTestCase {

	public static void main(String[] args) throws IOException 
	{
/*
Test case
------------------
1.Launch browser(chrome)
2.Open URL https://demo.opencart.com/
           https://demo.nopcommerce.com
3.validate title should be "your store"
4.close browser
 */     
		//1.Launch browser(chrome)
		ChromeDriver driver=new ChromeDriver();
		 //WebDriver driver=new EdgeDriver();
		 
		 //2.Open URL https://demo.opencart.com/
		 
		 driver.get("https://kppp.karnataka.gov.in/#/portal/portal-home");
		 driver.manage().window().maximize();
		 
		 
		 File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		 Files.copy(src, new File("C:\\Users\\91829\\eclipse-workspace\\webdriver\\screens\\takescrn.jpg"));
		 //3.validate title should be "your store"
		 String act_title=driver.getTitle();
		 
		 if(act_title.equals("nopCommerce demo store. Home page title"))
		 {
			 System.out.println("test passed");
			 
		 }
		 else 
		 {
			 System.out.println("test failed");
		 }
		 
		 
	  //4.close browser
		 driver.quit();

	}

}
