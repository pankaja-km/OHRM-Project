package com.domain.practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtils {
	
	public String readdataFromPropertyfile(String key) throws IOException {
		FileInputStream fis = new FileInputStream(IfactConstant.propertyfile);
		Properties p = new Properties();
		p.load(fis);
	String data = p.getProperty(key);
	return data;
		
		
	}
	
	public String dateAndTime() {
		Calendar c = Calendar.getInstance();
		 Date d = c.getTime();
		
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy hh-mm");
		return sdf.format(d);
	}
	
	
	public String readDataFromExcelFile(String sheet, int row, int cell) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream(IfactConstant.excelpathfile);
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
		return data;
	}

}
