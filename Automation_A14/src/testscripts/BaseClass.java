package testscripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
public class BaseClass {
	public WebDriver driver;//Declaration
	@Parameters("browser")
	@BeforeTest(groups = {"SmokeTest","Regression"})
	public void openBrowser(String browserName) {
		if(browserName.equals("chrome")) {
			driver=new ChromeDriver();
		}else if(browserName.equals("edge")) {
			driver=new EdgeDriver();
		}else if (browserName.equals("firefox")) {
			driver=new FirefoxDriver();
		}else {
			driver=new ChromeDriver();
		}
		//Initialization
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demowebshop.tricentis.com/");
		Reporter.log("openBrowser", true);
	}	@BeforeMethod(groups = {"SmokeTest","Regression"})
	public void login() {
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("spyel@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("12345678");
		driver.findElement(By.className("login-button")).click();
		Reporter.log("login", true);
	}	@AfterMethod(groups = {"SmokeTest","Regression"})
	public void logout() {
		driver.findElement(By.className("ico-logout")).click();
		Reporter.log("logout", true);
	}	@AfterTest(groups = {"SmokeTest","Regression"})
	public void closeBrowser() {
		driver.quit();
		Reporter.log("closeBrowser", true);
	}
}
