package test;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropdown {

	public static void main(String[] args) throws IOException 
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		WebElement selectDDEle=driver.findElement(By.xpath("//select[@id='country']"));
		Select selectcounty=new Select(selectDDEle);
		//selectcounty.selectByVisibleText("Canada");
		//selectcounty.selectByValue("china");
		//selectcounty.selectByIndex(9);
		
		//capture all the all options from dropdwon
		List<WebElement>options=selectcounty.getOptions();
		System.out.println(options.size());
		
		//printing the options
		for(int i=0;i<options.size();i++)
		{
		String list=options.get(i).getText();
		System.out.print(list+",");
		
		FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\Country.xlsx");
		XSSFWorkbook workbook=new XSSFWorkbook();
		XSSFSheet sheet=workbook.createSheet("Country");
		XSSFRow row1=sheet.createRow(0);
		
		
		
		row1.createCell(0).setCellValue(list);
		workbook.write(file);
		workbook.close();
		file.close();
			
		}
		
		
		
		
		
		//driver.close();	
		}

}
