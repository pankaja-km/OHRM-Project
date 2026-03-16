package pageOrientationPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class claimPagePOM {
	
	@FindBy(xpath="//a[text()='Employee Claims']")
	private WebElement employeeclaimslink;
	
	@FindBy(xpath="//label[text()='Employee Name']")
	private WebElement employeeName;
	
	@FindBy(xpath = "//button[text()=' Assign Claim ']")
	private WebElement AssignClaimButton;
	
	@FindBy(xpath="//input[@placeholder='Type for hints...']")
	private WebElement EmployeeClaimName;
	
	@FindBy(xpath="//textarea[@class='oxd-textarea oxd-textarea--active oxd-textarea--resize-vertical']")
	private WebElement Remarks;
	
	@FindBy(xpath="//button[text()=' Create ']")
	private WebElement createButton;
	
	@FindBy(xpath="//button[text()=' Cancel ']")
	private WebElement cancelbutton;
	
	public claimPagePOM(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
		}

	public WebElement getEmployeeclaimslink() {
		return employeeclaimslink;
	}

	public WebElement getEmployeeName() {
		return employeeName;
	}

	public WebElement getAssignClaimButton() {
		return AssignClaimButton;
	}

	public WebElement getEmployeeClaimName() {
		return EmployeeClaimName;
	}

	public WebElement getRemarks() {
		return Remarks;
	}

	public WebElement getCreateButton() {
		return createButton;
	}

	public WebElement getCancelbutton() {
		return cancelbutton;
	}
	   
	
	

}
