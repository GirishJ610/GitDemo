package day27;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class GetAllLinksCountANdUrls {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
        driver.get("https://kppp.karnataka.gov.in/#/portal/portal-home");
        driver.manage().window().maximize();
       driver.findElement(By.xpath("//div[@class='language language-ka']")).click();
        // 1. Find all elements with tag name "a"
        List<WebElement> allLinks = driver.findElements(By.tagName("a"));
        
        // 2. Print the total count
        System.out.println("Total links found: " + allLinks.size());

        // 3. Iterate and print href and text for each link
        for (WebElement link : allLinks) {
            String url = link.getAttribute("href");
            String text = link.getText();
            
            // Check if URL is not null or empty to avoid printing empty links
            if (url != null && !url.isEmpty()) {
                System.out.println("Text: " + text + " | URL: " + url);
            }
        }

	}

}
