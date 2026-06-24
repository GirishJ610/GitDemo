package day27;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAllLinks {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		String url = "https://kpppuat.karnataka.gov.in/#/portal/portal-home";
		driver.get(url);
		driver.manage().window().maximize();

		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("Links count in this page is:" + links.size());

		/*
		 * for(int i=0;i<links.size();i++) {
		 * 
		 * System.out.println(links.get(i).getText());
		 * 
		 *//**
			* 
			*//*
				 * }
				 */
		for (WebElement link : links) {
			String urls = link.getAttribute("href");
			//String text = link.getText();
			//System.out.println("Text: " + text + " | URL: " + url);
			System.out.println( "URL:" + url);
		}

		// links.get(0).click();
		// driver.close();

	}

}
