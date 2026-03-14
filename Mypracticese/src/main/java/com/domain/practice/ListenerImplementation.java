package com.domain.practice;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.google.common.io.Files;

public class ListenerImplementation extends BaseClass implements ITestListener  {
	
	ExtentReports report;
	ExtentTest test;
	JavaUtility j = new JavaUtility();
       

	@Override
	public void onTestStart(ITestResult result) {
		String Methodname = result.getName();
		test=report.createTest(Methodname);
		
	
}

	@Override
	public void onTestSuccess(ITestResult result) {
		String Methodname = result.getName();
		test.log(Status.PASS, Methodname+"Passed");
		      
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String name = result.getName();
		test.log(Status.FAIL, name+ "Failed");
		FileUtils f = new FileUtils();
	String	datestamp = f.dateAndTime();
		TakesScreenshot t =(TakesScreenshot)driver;
		File src = t.getScreenshotAs(OutputType.FILE);
		   File dest = new File("./Screenshots/"+name+datestamp+".png");
		  try {
			Files.copy(src, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
                     String methodname1 = result.getName();
                     test.log(Status.SKIP, methodname1+"Skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		//String datestamp = j.dateAndTime("dd-MM-yyyy hh-mm-ss");
		ExtentSparkReporter reporter = new ExtentSparkReporter("./ExtentsReports/reports.html");
		reporter.config().setDocumentTitle("MySeleniumProject");
		reporter.config().setReportName("OhrmProject");
		reporter.config().setTheme(Theme.DARK);
		
	report = new ExtentReports();
	report.attachReporter(reporter);
	
	report.setSystemInfo("URL", "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	report.setSystemInfo("TestEnginner", "Pankaja");
	report.setSystemInfo("Os", "Windows");
	report.setSystemInfo("Browser", "Chrome");
	}

	@Override
	public void onFinish(ITestContext context) {
		report.flush();
	}

}
