package learn_page_object_model;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegesterPage {
	@FindBy(id="gender-male")
	private WebElement maleRadio;
	@FindBy(id="gender-female")
	private WebElement femaleRadio;
	@FindBy(id="FirstName")
	private WebElement firstName;
	@FindBy(id="LastName")
	private WebElement lastName;
	@FindBy(id="Email")
	private WebElement email;
	@FindBy(id="Password")
	private WebElement pwd;
	@FindBy(id="ConfirmPassword")
	private WebElement conPwd;
	@FindBy(id="register-button")
	private WebElement registerBtn;
	
	public RegesterPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	public WebElement getMaleRadio() {
		return maleRadio;
	}
	public WebElement getFemaleRadio() {
		return femaleRadio;
	}
	public WebElement getFirstName() {
		return firstName;
	}
	public WebElement getLastName() {
		return lastName;
	}
	public WebElement getEmail() {
		return email;
	}
	public WebElement getPwd() {
		return pwd;
	}
	public WebElement getConPwd() {
		return conPwd;
	}
	public WebElement getRegisterBtn() {
		return registerBtn;
	}
}
