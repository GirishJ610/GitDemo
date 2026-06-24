package practice;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EdgeInvoke {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		String url="https://kppp.karnataka.gov.in/#/portal/portal-home";
		driver.get(url);
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//div[contains(text(),'English')] ")).click();
		Thread.sleep(2500);
		driver.findElement(By.linkText("Important Links")).click();
		driver.findElement(By.linkText("GOK Portal")).click();
		Thread.sleep(2500);
		
		Thread.sleep(2500);
		Set<String> s1=driver.getWindowHandles();
		Iterator<String> i1 =s1.iterator();
		String parentWindow = i1.next();
		String childWindowOne = i1.next();
		String childWindowTwo = i1.next();
		driver.switchTo().window(parentWindow);
		Thread.sleep(2500);
		driver.findElement(By.id("loginButton")).click();
		//driver.findElement(By.xpath("//div[contains(text(),'English')] ")).click();
		driver.switchTo().window(childWindowTwo);
				Thread.sleep(2500);
		//driver.switchTo().window(childWindowTwo);
		driver.findElement(By.id("username")).sendKeys("suma_S");
		driver.findElement(By.id("password")).sendKeys("welcome");
		driver.findElement(By.id("kc-login")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.findElement(By.xpath("//button[@id='cancelBTNButton']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Goods Indents']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
		driver.findElement(By.xpath("(//a[@id='createIndentIdSilder'])[1]")).click();
		driver.findElement(By.cssSelector("#giNameInputField")).sendKeys("GOODS INDENT");
		driver.findElement(By.cssSelector("#giDescriptionTextArea")).sendKeys("GOODS INDENT");
		driver.findElement(By.cssSelector("#gicommentsTextArea")).sendKeys("GOODS INDENT");
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollBy(0,600)");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.xpath("(//span[@class='checkmark'])[2]")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//button[@id='idNextLabel Button']")).click();
		Thread.sleep(3000);
	}

}
