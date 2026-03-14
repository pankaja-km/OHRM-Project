package pageOrientationPOM;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PIMPage {
	
	@FindBy(xpath = "//span[@class='oxd-topbar-body-nav-tab-item'] ")
	private WebElement configurationLink;
	
	@FindBy(xpath="//a[text()='Employee List']")
	private WebElement employelistLink;
	
	@FindBy(linkText = "Add Employee")
	private WebElement AddEmployeeLink;
	
	@FindBy(linkText = "Reports")
	private WebElement Reportslink;
	
	@FindBy(name="firstName")
	private WebElement AddEmployeenametbx;
	
	@FindBy(name="middleName")
	private WebElement AddMiddleNametbx;
	
	@FindBy(name="lastName")
	private WebElement AddlastNametbx;
	
	@FindBy(xpath="//span[@class='oxd-switch-input oxd-switch-input--active --label-right']")
	private WebElement CreateLoginRadioButton;
	
	@FindBy(xpath="//input[@fdprocessedid='ruc5zd']")
	private WebElement usernametbx;
	
	@FindBy(xpath="//input[@fdprocessedid='7rnl12']")
	private WebElement passwordtbx;
	
	@FindBy(xpath="//input[@fdprocessedid='v6o4bv']")
	private WebElement confirmPasswordtbx;
	
	@FindBy(xpath="//button[text()=' Save ']")
	private WebElement saveButton;
	
	@FindBy(xpath="//button[text()=' Cancel ']")
	private WebElement cancelbutton;
	
	public PIMPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getConfigurationLink() {
		return configurationLink;
	}

	public WebElement getEmployelistLink() {
		return employelistLink;
	}

	public WebElement getAddEmployeeLink() {
		return AddEmployeeLink;
	}

	public WebElement getReportslink() {
		return Reportslink;
	}

	public WebElement getAddEmployeenametbx() {
		return AddEmployeenametbx;
	}

	public WebElement getAddMiddleNametbx() {
		return AddMiddleNametbx;
	}

	public WebElement getAddlastNametbx() {
		return AddlastNametbx;
	}

	public WebElement getCreateLoginRadioButton() {
		return CreateLoginRadioButton;
	}

	public WebElement getUsernametbx() {
		return usernametbx;
	}

	public WebElement getPasswordtbx() {
		return passwordtbx;
	}

	public WebElement getConfirmPasswordtbx() {
		return confirmPasswordtbx;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}

	public WebElement getCancelbutton() {
		return cancelbutton;
	}
	

	
	
	
}
