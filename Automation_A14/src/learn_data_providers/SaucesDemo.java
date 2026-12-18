package learn_data_providers;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class SaucesDemo {
	@DataProvider
	public Object[][] getData(){
		Object[][]data= {{"standard_user","secret_sauce"},
				       {"locked_out_user","secret_sauce"},
				       {"problem_user","secret_sauce"},
				      {"performance_glitch_user","secret_sauce"},
				      {"error_user","secret_sauce"},
				      {"visual_user","secret_sauce"}
				};
		return data;
	}
     @Parameters({"username","pwd"})
     @Test(dataProvider = "getData")
     public void login(String username,String pwd) {
    	 WebDriver driver=new ChromeDriver();
    	 driver.manage().window().maximize();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	 driver.get("https://www.saucedemo.com/");
	 driver.findElement(By.id("user-name")).sendKeys(username);
	 driver.findElement(By.id("password")).sendKeys(pwd);
	 driver.findElement(By.id("login-button")).click();
	 driver.quit();
     }
   }