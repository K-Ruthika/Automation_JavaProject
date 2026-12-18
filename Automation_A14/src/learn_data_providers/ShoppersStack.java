package learn_data_providers;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ShoppersStack {
	@DataProvider
	public Object[][] getData(){
		Object[][]data= {{"Maha","lakshmi","Female","9442778680","maha1234@gmail.com","Maha@2424","Maha@2424"},
			             {"Sree","nandha","Female","9876543210","sreenandha@gmail.com","Sree@222","Sree@222"},
			             {"Aardhra","nair","Female","9876543210","aadhra@gmail.com","Aaradhra@11","Aaradhra@11"},
			             {"Ruthika","ruthi","Female","9845671230","ruthika@gmail.com","Ruthi@123","Ruthi@123"},
			             {"Pavithra","pavi","Female","9785674567","pavithra@gmail.com","Pavi@123","Pavi@123"}
			
		};
		return data;

}
	 @Parameters({"firstName","lastName","gender","phoneNumber","email","pwd","conPwd"})
     @Test(dataProvider = "getData")
     public void login(String firstName,String lastName,String gender,String phoneNumber,String email,String pwd,String conPwd) throws InterruptedException {
    	 WebDriver driver=new ChromeDriver();
    	 driver.manage().window().maximize();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	 driver.get("https://www.shoppersstack.com/");
	 Thread.sleep(10000);
	 driver.findElement(By.id("loginBtn")).click();
	 driver.findElement(By.xpath("//span[text()='Create Account']")).click();
	 driver.findElement(By.id("First Name")).sendKeys(firstName);
	 driver.findElement(By.id("Last Name")).sendKeys(lastName);
	 driver.findElement(By.xpath("//span[text()='"+gender+"']")).click();
	 driver.findElement(By.id("Phone Number")).sendKeys(phoneNumber);
  	 driver.findElement(By.id("Email Address")).sendKeys(email);
	 driver.findElement(By.id("Password")).sendKeys(pwd);
	 driver.findElement(By.id("Confirm Password")).sendKeys(conPwd);
	 driver.findElement(By.id("Terms and Conditions")).click();
	 driver.findElement(By.id("btnDisabled")).click();
	 driver.quit();
}
}