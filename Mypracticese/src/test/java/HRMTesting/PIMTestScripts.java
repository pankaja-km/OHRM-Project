package HRMTesting;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.domain.practice.BaseClass;
import com.domain.practice.FileUtils;
import com.domain.practice.ListenerImplementation;

import pageOrientationPOM.HomePagePOM;
import pageOrientationPOM.PIMPage;



@Listeners(ListenerImplementation.class)

public class PIMTestScripts extends BaseClass {
	
	FileUtils f = new FileUtils();
	
	@Test
	
	public void addEmployeeData() throws EncryptedDocumentException, IOException {
		
       HomePagePOM hp = new HomePagePOM(driver);
       hp.getPimLink().click();
       PIMPage pim = new PIMPage(driver);
       pim.getAddEmployeeLink().click();
     //WebElement name = pim.getAddEmployeenametbx();
     Reporter.log("Name works", true);
       String empname = f.readDataFromExcelFile("EmployeeData", 1, 1);
       pim.getAddEmployeenametbx().sendKeys(empname);
      String empmiddlename = f.readDataFromExcelFile("EmployeeData", 1, 2);
      pim.getAddMiddleNametbx().sendKeys(empmiddlename);
     String emplastname = f.readDataFromExcelFile("EmployeeData", 1, 3);
      pim.getAddlastNametbx().sendKeys(emplastname);
      pim.getCreateLoginRadioButton().click();
     String username = f.readDataFromExcelFile("EmployeeData", 1, 4);
      pim.getUsernametbx().sendKeys(username);
      String psw = f.readDataFromExcelFile("EmployeeData", 1, 5);
      pim.getPasswordtbx().sendKeys(psw);
       String cnfpsw = f.readDataFromExcelFile("EmployeeData", 1, 6);
       pim.getConfirmPasswordtbx().sendKeys(cnfpsw);
       
	}

}
