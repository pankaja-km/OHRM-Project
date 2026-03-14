package TestMyPractice;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class ReadingDataFromExcel {

	public static void main(String[] args) throws IOException {
		
		//FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\TestData\\MyTestExcel.xlsx");
		FileInputStream file = new FileInputStream("C:\\Users\\Pankaja\\eclipse-workspace\\SeleniumDemo1\\Mypracticese\\src\\test\\resources\\TestData\\MyTestExcel.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		XSSFSheet sheet =  workbook.getSheet("sheet1");
		 int totalrows = sheet.getLastRowNum();
         int totalcells = sheet.getRow(1).getLastCellNum();        
	System.out.println("number of rows" +totalrows);
	System.out.println("number of cells" +totalcells);
	
	   for(int r = 0; r<= totalrows; r++)
	   {
		   
		                        XSSFRow currentrow = sheet.getRow(r);
	   
		   
		   for(int c= 0; c<totalcells ; c++)
		   {
			         XSSFCell cell = currentrow.getCell(c);
			    System.out.println(cell.toString()+"\t");     
		
	}
		   System.out.println();
	
	   }
	   workbook.close();
	   file.close();
	
	}

}
