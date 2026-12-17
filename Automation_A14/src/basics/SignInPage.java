package basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
public class SignInPage {//Declaration
	@FindBy(xpath="//input[@id='Email']")
	private WebElement emailTbx;
	@FindBy(id="Password")
	private WebElement pwdTbx;
	@FindBy(id="RememberMe")
	private WebElement checkbox;
	@FindBy(className = "login-button")
	private WebElement loginBtn;
	
	public SignInPage(WebDriver driver) {//Lazy initialization(proxy address)
		PageFactory.initElements(driver,this);
	}
//	Utilization
	public void setLogin(String email,String pwd) {
		emailTbx.clear();//Actual Initialization
		checkbox.click();
		loginBtn.click();
	}
}
