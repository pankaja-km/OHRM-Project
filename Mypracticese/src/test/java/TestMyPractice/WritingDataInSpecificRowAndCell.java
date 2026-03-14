package TestMyPractice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDataInSpecificRowAndCell {

	public static void main(String[] args) throws IOException {
		
		FileOutputStream file = new FileOutputStream("C:\\Users\\Pankaja\\eclipse-workspace\\SeleniumDemo1\\Mypracticese\\src\\test\\resources\\TestData\\myfileRandomData_dynamic.xlsx");	
		XSSFWorkbook workbook = new XSSFWorkbook();
	         XSSFSheet sheet = workbook.createSheet("dynamic data");
	         
	         
	          XSSFRow row = sheet.createRow(3);
	              
	                  XSSFCell cell = row.createCell(4);   
	                  cell.setCellValue("Automation Testing");
	                      
	                       
	                       workbook.write(file);
	                       workbook.close();
	                       file.close();
	          System.out.println("File is created");    

	}

}
