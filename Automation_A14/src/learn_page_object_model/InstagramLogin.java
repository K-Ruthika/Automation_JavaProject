package learn_page_object_model;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InstagramLogin {
    @FindBy(name="email")
    private WebElement emailTxb;
    @FindBy(name="pass")
    private WebElement pwd;
    @FindBy(xpath="//span[text()='Log in']")
    private WebElement loginBtn;
    
    public InstagramLogin(WebDriver driver) {
 	   PageFactory.initElements(driver,this);
 	}

	public WebElement getEmailTxb() {
		return emailTxb;
	}

	public WebElement getPwd() {
		return pwd;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}
    
}
