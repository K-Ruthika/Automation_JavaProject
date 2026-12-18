package learn_page_object_model;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	@FindBy(id ="Email")
	private WebElement emailTbx;
	@FindBy(id ="Password")
	private WebElement pwdTbx;
	@FindBy(id ="RememberMe")
	private WebElement checkBox;
	@FindBy(className="login-button")
	private WebElement loginBtn;
	
	public LoginPage(WebDriver driver) {
	   PageFactory.initElements(driver,this);
	}
	
	public WebElement getEmailTbx() {
		return emailTbx;
	}
	public WebElement getPwdTbx() {
		return pwdTbx;
	}
	public WebElement getCheckBox() {
		return checkBox;
	}
	public WebElement getLoginBtn() {
		return loginBtn;
	}

}
