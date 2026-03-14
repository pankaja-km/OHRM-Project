package pageOrientationPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPagePOM {
	
	@FindBy(xpath = "//input[@fdprocessedid='wgkew9']")
	private WebElement untbx;
	
	@FindBy(xpath="//input[@placeholder='Type for hints...']")
	private WebElement employeeName;
	
	@FindBy(xpath = "//button[text()=' Reset ']")
	private WebElement resetButton;
	
	@FindBy(xpath = "//button[text()=' Search ']")
	private WebElement Searchbutton;
	
	@FindBy(xpath ="//button[text()=' Add ']")
	private WebElement addbutton;
	
	
	public AdminPagePOM(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}


	public WebElement getUntbx() {
		return untbx;
	}


	public WebElement getEmployeeName() {
		return employeeName;
	}


	public WebElement getResetButton() {
		return resetButton;
	}


	public WebElement getSearchbutton() {
		return Searchbutton;
	}


	public WebElement getAddbutton() {
		return addbutton;
	}
	
	
	

}
