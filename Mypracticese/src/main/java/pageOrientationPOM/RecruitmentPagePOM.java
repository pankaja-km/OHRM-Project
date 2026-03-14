package pageOrientationPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RecruitmentPagePOM {
	
	@FindBy(linkText = "Candidates")
	private WebElement candidatesButton;
	
	@FindBy(linkText = "Vacancies")
	private WebElement VacanciesButton;
	
	@FindBy(xpath="//button[text()=' Add '] ")
    private WebElement addButton;
	
	@FindBy(name="firstName")
	private WebElement FirstName;
	
	@FindBy(name="middleName")
	private WebElement middlename;
	
	@FindBy(name="lastName")
	private WebElement lastName;
	
	@FindBy(xpath="//input[@fdprocessedid='anceg']")
	private WebElement emailfield;
	
	@FindBy(xpath="//input[@fdprocessedid='w2ueul']")
	private WebElement contactNumber;
	
	@FindBy(xpath="//textarea[@class='oxd-textarea oxd-textarea--active oxd-textarea--resize-vertical']")
	private WebElement notesarea;
	
	@FindBy(xpath="//button[text()=' Save ']")
	private WebElement saveButton;
	
	@FindBy(xpath="//button[text()=' Cancel ']")
	private WebElement CancelButton;
	
	public RecruitmentPagePOM(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getCandidatesButton() {
		return candidatesButton;
	}

	public WebElement getVacanciesButton() {
		return VacanciesButton;
	}

	public WebElement getAddButton() {
		return addButton;
	}

	public WebElement getFirstName() {
		return FirstName;
	}

	public WebElement getMiddlename() {
		return middlename;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public WebElement getEmailfield() {
		return emailfield;
	}

	public WebElement getContactNumber() {
		return contactNumber;
	}

	public WebElement getNotesarea() {
		return notesarea;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}

	public WebElement getCancelButton() {
		return CancelButton;
	}
	
	
	
	
	
}
