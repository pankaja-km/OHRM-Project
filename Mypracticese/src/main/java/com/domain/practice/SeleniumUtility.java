package com.domain.practice;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SeleniumUtility {
	
	

	public void maximizeBrowser(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	public void implicitlyWait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	public void navigateToApplication(WebDriver driver, String url ) {
		driver.get(url);
	}
	
	public void closeTheBrowser(WebDriver driver) {
		driver.quit();
	}
	
	public void selectOptionFromDropDown(WebElement element, int index) {
    Select s = new Select(element);
    s.selectByIndex(index);
		
	}
	
	public void selectoptionFromDDByText(WebElement element, String text) {
		Select s1 = new Select(element);
		s1.selectByValue(text);
	}

}
