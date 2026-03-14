package TestMyPractice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DynamicDataIntoExcel {

	public static void main(String[] args) throws IOException {
	      
		 FileOutputStream file = new FileOutputStream("C:\\Users\\Pankaja\\eclipse-workspace\\SeleniumDemo1\\Mypracticese\\src\\test\\resources\\TestData\\myfile1_dynamic.xlsx");	
		XSSFWorkbook workbook = new XSSFWorkbook();
	         XSSFSheet sheet = workbook.createSheet("dynamic data");
	         
	         
	         Scanner sc = new Scanner(System.in);
	          System.out.println("Enter the rows");
	                     int rows = sc.nextInt();
	          System.out.println("Enter the cells");
	                     int cells = sc.nextInt();
	                     
	      for(int r=0; r<=rows ; r++ ) 
	      {
	    	                     XSSFRow creatingrows = sheet.createRow(r);
	    	  
	    	  for(int c=0; c<cells ; c++)
	    	  {
	    		 XSSFCell creatingcells = creatingrows.createCell(c);
	    				    creatingcells.setCellValue(sc.next());
	    	  }
			
		}               
	              
	                       
	                       
	                      
	                       
	                       workbook.write(file);
	                       workbook.close();
	                       file.close();
	          System.out.println("File is created");    

	}

}
