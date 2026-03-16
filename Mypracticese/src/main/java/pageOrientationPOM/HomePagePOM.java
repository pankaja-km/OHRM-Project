package pageOrientationPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePagePOM {
         @FindBy(xpath ="//span[@class='oxd-userdropdown-tab']")
          private WebElement profileLink;
         
         
         @FindBy(linkText = "Logout")
         private WebElement logoutlink;
         
         @FindBy(xpath="//span[text()='User Management ']")
         private WebElement usermanagementlink;
         
         @FindBy(xpath="//span[text()='Job ']")
         private WebElement joblink;
         
         @FindBy(xpath="//span[text()='Organization ']")
         private WebElement organisationlink;
         
         @FindBy(xpath="//span[text()='Qualifications ']")
         private WebElement qualificationlink;
         
         @FindBy(linkText = "Nationalities")
         private WebElement nationalitieslink;
         
         @FindBy(linkText = "Corporate Branding")
         private WebElement CorporateeBrandingtlink;
         
         @FindBy(xpath="//span[text()='Configuration ']")
         private WebElement configurationlink;
         
         @FindBy(xpath="//a[@class='oxd-main-menu-item active']")
         private WebElement adminbutton;
         
        @FindBy(xpath="//span[text()='PIM']") 
        private WebElement PimLink;
        
        @FindBy(xpath="//span[text()='Recruitment']")
        private WebElement recruitmentPage;
        
        @FindBy(xpath="//span[text()='Claim']")
        private WebElement claimLink;
         
         
         
         
         
         
         
         
         
         
         
         
         
         
         
         public WebElement getClaimLink() {
			return claimLink;
		}


		public WebElement getRecruitmentPage() {
			return recruitmentPage;
		}


		public WebElement getPimLink() {
			return PimLink;
		}


		public WebElement getAdminbutton() {
			return adminbutton;
		}


		public WebElement getUsermanagementlink() {
			return usermanagementlink;
		}


		public WebElement getJoblink() {
			return joblink;
		}


		public WebElement getOrganisationlink() {
			return organisationlink;
		}


		public WebElement getQualificationlink() {
			return qualificationlink;
		}


		public WebElement getNationalitieslink() {
			return nationalitieslink;
		}


		public WebElement getCorporateeBrandingtlink() {
			return CorporateeBrandingtlink;
		}


		public WebElement getConfigurationlink() {
			return configurationlink;
		}


		public HomePagePOM(WebDriver driver) {
        	 PageFactory.initElements(driver, this);
         }


		public WebElement getProfileLink() {
			return profileLink;
		}


		public WebElement getLogoutlink() {
			return logoutlink;
		}
   
         
         

}
