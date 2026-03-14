package com.domain.practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import pageOrientationPOM.HomePagePOM;
import pageOrientationPOM.LoginPagePOM;

public class BaseClass {

	public static WebDriver driver;
	FileUtils f = new FileUtils();
	SeleniumUtility s = new SeleniumUtility();
	
	//pre conditions
	
	@BeforeSuite
	public void connectToDB() {
		Reporter.log("Connected to DB", true);
		
	}
	
	@BeforeTest
	public void launchtheBrowser() throws IOException {
		driver = new ChromeDriver();
		s.maximizeBrowser(driver);
		s.implicitlyWait(driver);
		String url = f.readdataFromPropertyfile("url");
		s.navigateToApplication(driver, url);
		Reporter.log("browser is launched", true);
	
	}
	
	@BeforeMethod
	public void loginToWebsite() throws IOException {
		LoginPagePOM lp = new LoginPagePOM(driver);
		String un = f.readdataFromPropertyfile("username");
		lp.getUntbx().sendKeys(un);
		String psw = f.readdataFromPropertyfile("password");
		lp.getPstbx().sendKeys(psw);
		lp.getLgbtn().click();
		Reporter.log("Logged in successfully",true);
	}
	
	@AfterMethod
	public void logoutFromWebsite() {
		HomePagePOM hp = new HomePagePOM(driver);
		hp.getProfileLink().click();
		hp.getLogoutlink().click();
		Reporter.log("Logged out successful", true);
	}
	
	@AfterTest
	public void closeBrowser() {
		s.closeTheBrowser(driver);
		Reporter.log("Closed the browser", false);
	}
	@AfterSuite
	public void DisconnectFromDB() {
		Reporter.log("Disconnected from DB", true);
	}
	
}
