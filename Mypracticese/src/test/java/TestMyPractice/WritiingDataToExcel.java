package TestMyPractice;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritiingDataToExcel {

	public static void main(String[] args) throws IOException {
		
		
         XSSFWorkbook workbook = new XSSFWorkbook();
         XSSFSheet sheet = workbook.createSheet("data");
               XSSFRow row1 = sheet.createRow(0);
                       row1.createCell(0).setCellValue("automation");
                       row1.createCell(1).setCellValue(1234);
                       row1.createCell(2).setCellValue("test");
                                          
                       
                       XSSFRow row2 = sheet.createRow(1);
                       row2.createCell(0).setCellValue("new automation");
                       row2.createCell(1).setCellValue(5678);
                       row2.createCell(2).setCellValue("new"); 
                       
                       
                       FileOutputStream file = new FileOutputStream("C:\\Users\\Pankaja\\eclipse-workspace\\SeleniumDemo1\\Mypracticese\\src\\test\\resources\\TestData\\myfile.xlsx");
                       
                       workbook.write(file);
                       workbook.close();
                       file.close();
          System.out.println("File is created");             
                       
                       
	}

}
