package HRMTesting;

import java.util.Base64;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.domain.practice.BaseClass;
import com.domain.practice.ListenerImplementation;

import pageOrientationPOM.AdminPagePOM;
import pageOrientationPOM.HomePagePOM;

@Listeners(ListenerImplementation.class)


public class LeavePage extends BaseClass {
	
	@Test
	public void loginPageTesting(){
		Reporter.log("Login Page testing is successful", true);
		
	}

	@Test
	public void leavepageTesting() {
		driver.findElement(By.xpath("//a[@class='oxd-main-menu-item active']")).click();
	
		
	}
	
	@Test
	public void addusertestInAdmin() {
		//HomePagePOM hp = new HomePagePOM(driver);
		//hp.getAdminbutton().click();
		driver.findElement(By.xpath("//span[text()='Admin']")).click();
		AdminPagePOM ap = new AdminPagePOM(driver);
		ap.getAddbutton().click();
		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("Liam  hoo  hoo");
		driver.findElement(By.xpath("//input[@fdprocessedid='xdm6rr']")).sendKeys("TestEmployee");
		driver.findElement(By.xpath("//input[@fdprocessedid='s4zsgb']")).sendKeys("password");
		driver.findElement(By.xpath("//input[@fdprocessedid='av0r6s']")).sendKeys("password");
	}
}
