package learn_testscripts;

//import java.time.Duration;

//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseClass {
	public static WebDriver driver;
	@BeforeClass(groups ={"SmokeTesting","Regression"})
	public void openBrowser() {
//		driver=new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//		driver.get("https://demowebshop.tricentis.com/");
		Reporter.log("OpenBrowser",true);
	}
	@BeforeMethod(groups ={"SmokeTesting","Regression"})
	public void login() {
//		driver.findElement(By.className("ico-login")).click();
//		driver.findElement(By.id("Email")).sendKeys("mahalakshmi2408@gmail.com");
//		driver.findElement(By.id("Password")).sendKeys("Mahalakshmi@2006");
//		driver.findElement(By.className("login-button")).click();
		Reporter.log("Login",true);
	}
	@AfterMethod(groups ={"SmokeTesting","Regression"})
	public void logout() {
//		driver.findElement(By.className("ico-logout")).click();
		Reporter.log("Logout",true);
	}
	@AfterClass(groups ={"SmokeTesting","Regression"})
	public void closeBrowser() {
//		driver.quit();
		Reporter.log("Close Browser",true);
	}
}
