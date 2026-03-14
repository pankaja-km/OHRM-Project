package com.domain.practice;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.WebDriver;



public class JavaUtility {
	
	public String dateAndTime(String pattern) {
		Calendar c = Calendar.getInstance();
		Date d = c.getTime();
		SimpleDateFormat sdf = new SimpleDateFormat();
		String data = sdf.format(d);
		return data;
	}
}
