package basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
@FindBy(id="gender-male")
private WebElement maleRadio;
@FindBy(xpath = "//label[text()='Female']/preceding-sibling::input")
private WebElement femaleRadio;
@FindBy(name = "FirstName")
private WebElement firstNameTbx;
@FindBy(id = "LastName")
private WebElement lastNameTbx;
@FindBy(css = "input[data-val-required='Email is required.']")
private WebElement emailTbx;
@FindBy(xpath = "(//input[@type='password'])[1]")
private WebElement pwdtbx;
@FindBy(id="ConfirmPassword")
private WebElement confirmPasswordTbx;
@FindBy(className = "register-next-step-button")
private WebElement registerBtn;

public RegisterPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}
public void registerMaleAccount(String fn,String ln,String email, String pwd,String conPwd) {
	maleRadio.click();
	firstNameTbx.sendKeys(fn);
	lastNameTbx.sendKeys(ln);
	emailTbx.sendKeys(email);
	pwdtbx.sendKeys(pwd);
	confirmPasswordTbx.sendKeys(conPwd);
	registerBtn.click();
}
public void registerFemaleAccount(String fn,String ln,String email, String pwd,String conPwd) {
	femaleRadio.click();
	firstNameTbx.sendKeys(fn);
	lastNameTbx.sendKeys(ln);
	emailTbx.sendKeys(email);
	pwdtbx.sendKeys(pwd);
	confirmPasswordTbx.sendKeys(conPwd);
	registerBtn.click();
}
}
