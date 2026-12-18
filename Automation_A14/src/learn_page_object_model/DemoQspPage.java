package learn_page_object_model;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DemoQspPage {
	@FindBy(xpath ="//p[text()='UI Testing Concepts']")
    private WebElement uiTesting;
	
	public DemoQspPage(WebDriver driver) {
	 	   PageFactory.initElements(driver,this);
	 	}

	public WebElement getUiTesting() {
		return uiTesting;
	}
}
