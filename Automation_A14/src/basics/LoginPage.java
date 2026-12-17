package basics;
//POM Class

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//POM class
public class LoginPage {
	private WebElement emailTbx;
	private WebElement pwdTbx;//Declaration
	private WebElement checkbox;
	private WebElement loginBtn;
	
public LoginPage(WebDriver driver) {//Initialization
	emailTbx=driver.findElement(By.id("Email"));
	pwdTbx=driver.findElement(By.id("Password"));
	checkbox=driver.findElement(By.id("RememberMe"));
	loginBtn=driver.findElement(By.className("login-button"));
}
public void setLogin(String email,String pwd) {//Utilization
	emailTbx.sendKeys(email);
	pwdTbx.sendKeys(pwd);
	checkbox.click();
	loginBtn.click();
}
}
