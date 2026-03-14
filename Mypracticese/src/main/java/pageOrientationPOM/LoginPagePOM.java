package pageOrientationPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPagePOM {
	@FindBy(name = "username")
	private WebElement untbx;
	
	@FindBy(name = "password")
	private WebElement pstbx;
	
	@FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button'] ")
	private WebElement lgbtn;
	
	
	//initialization
	
	public LoginPagePOM(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}



	
	//utilization 
	public WebElement getUntbx() {
		return untbx;
	}


	public WebElement getPstbx() {
		return pstbx;
	}


	public WebElement getLgbtn() {
		return lgbtn;
	}
	

}
