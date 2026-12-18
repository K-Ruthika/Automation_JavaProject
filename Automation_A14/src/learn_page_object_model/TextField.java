package learn_page_object_model;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TextField {
	@FindBy(id = "name")
	private WebDriver name;
	@FindBy(id ="email")
	private WebDriver email;
	@FindBy(id ="password")
	private WebDriver pwd;
	@FindBy(xpath ="//button[text()='Register']")
	private WebDriver registerBtn;
	
	public TextField(WebDriver driver) {
	 PageFactory.initElements(driver,this);
}
	public WebDriver getName() {
		return name;
	}

	public WebDriver getEmail() {
		return email;
	}

	public WebDriver getPwd() {
		return pwd;
	}

	public WebDriver getRegisterBtn() {
		return registerBtn;
	}
}
