package learn_page_object_model;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DWSWelcomePage {
	@FindBy(className = "ico-register")
	private WebDriver registerLink;
	@FindBy(className = "ico-login")
	private WebDriver loginLink;
	@FindBy(className = "cart-label")
	private WebDriver cartLink;
	@FindBy(xpath ="//span[text()='Wishlist']")
	private WebDriver wishlistLink;
	
	public DWSWelcomePage(WebDriver driver) {
		 PageFactory.initElements(driver,this);
}

	public WebDriver getRegisterLink() {
		return registerLink;
	}

	public WebDriver getLoginLink() {
		return loginLink;
	}

	public WebDriver getCartLink() {
		return cartLink;
	}

	public WebDriver getWishlistLink() {
		return wishlistLink;
	}
}
