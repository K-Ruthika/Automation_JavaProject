package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
//Test Class
public class Exec {
	@Test
public void tc_01() {
	WebDriver driver=new ChromeDriver();
//	driver.manage().window().maximize();
//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("https://demowebshop.tricentis.com/login");
	SignInPage l=new SignInPage(driver);
	l.setLogin("invalid@email.com", "12345678");
//	driver.navigate().refresh();
//	l.setLogin("jerry2018@email.com", "12345678");
}@Test
public void tc_02() throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/register");
	RegisterPage r=new RegisterPage(driver);
//	r.getMaleRadio().click();
r.registerMaleAccount("Naruto","Uzumaki", "Naruto@leafvillage", "Hinata", "Sakura");
	
}@Test
public void tc_03() throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/register");
RegisterPage r=new RegisterPage(driver);
r.registerFemaleAccount("Samantha","Prabhu","Sam@email.com","Raj","Dev");
}
}
