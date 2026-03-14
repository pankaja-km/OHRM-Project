package HRMTesting;



import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.domain.practice.BaseClass;
import com.domain.practice.FileUtils;
import com.domain.practice.ListenerImplementation;

import pageOrientationPOM.HomePagePOM;
import pageOrientationPOM.RecruitmentPagePOM;

@Listeners(ListenerImplementation.class)

public class RecruitmentPageScriptsTest extends BaseClass{

	@Test
	
	public void addCandidates() throws EncryptedDocumentException, IOException {
		HomePagePOM hp = new HomePagePOM(driver);
		hp.getRecruitmentPage().click();
		RecruitmentPagePOM rp = new RecruitmentPagePOM(driver);
		rp.getCandidatesButton().click();
		rp.getAddButton().click();
		FileUtils f= new FileUtils();
		String candName = f.readDataFromExcelFile("candidatesData", 1, 1);
		rp.getFirstName().sendKeys(candName);
		String candMidName = f.readDataFromExcelFile("candidatesData", 1, 2);
		rp.getMiddlename().sendKeys(candMidName);
		String candLastName = f.readDataFromExcelFile("candidatesData", 1, 3);
		rp.getLastName().sendKeys(candLastName);
		/*String email = f.readDataFromExcelFile("candidatesData", 1, 4);
		rp.getEmailfield().sendKeys(email);
		String contactNum = f.readDataFromExcelFile("candidatesData", 1, 5);
		rp.getContactNumber().sendKeys(contactNum);*/
		String Notes = f.readDataFromExcelFile("candidatesData", 1, 6);
		rp.getNotesarea().sendKeys(Notes);
		rp.getSaveButton().click();
		
	}
}
