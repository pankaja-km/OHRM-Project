package HRMTesting;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import com.domain.practice.BaseClass;

import pageOrientationPOM.HomePagePOM;
import pageOrientationPOM.claimPagePOM;

public class claimPageTest extends BaseClass {
	
	@Test 
	
	public void claimPage() {
		HomePagePOM hp = new HomePagePOM(driver);
		hp.getClaimLink().click();
		claimPagePOM cp = new claimPagePOM(driver);
		cp.getEmployeeclaimslink().click();
		cp.getAssignClaimButton().click();
		//cp.getEmployeeName().sendKeys("TestEmployee");
		cp.getEmployeeClaimName().sendKeys("Claimname");
		cp.getCancelbutton().click();
		
	}

}
