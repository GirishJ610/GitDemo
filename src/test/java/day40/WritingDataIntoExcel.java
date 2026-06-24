package day40;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDataIntoExcel {

	public static void main(String[] args) throws IOException 
	{
		FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\myfile.xlsx");
		XSSFWorkbook workbook=new XSSFWorkbook();
		XSSFSheet sheet=workbook.createSheet("Data");
		XSSFRow row1=sheet.createRow(0);
		row1.createCell(0).setCellValue("java");
		row1.createCell(1).setCellValue(1221);
		row1.createCell(2).setCellValue("Worls");
		
		XSSFRow row2=sheet.createRow(1);
		row2.createCell(0).setCellValue("Jaya");
		row2.createCell(1).setCellValue(121);
		row2.createCell(2).setCellValue("Wlls");
		
		XSSFRow row3=sheet.createRow(2);
		row3.createCell(0).setCellValue("Love");
		row3.createCell(1).setCellValue(211);
		row3.createCell(2).setCellValue("God");
		
		workbook.write(file);
		workbook.close();
		file.close();
		
		System.out.println("File is Created Successfully...");
		
		
		
		

	}
	

}
