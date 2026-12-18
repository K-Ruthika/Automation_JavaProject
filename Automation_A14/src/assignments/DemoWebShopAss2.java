package assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DemoWebShopAss2 {
	@Test
	public void register(){
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.xpath("//a[text()='Register']")).click();
		driver.findElement(By.id("gender-female")).click();
		driver.findElement(By.id("FirstName")).sendKeys("V");
		driver.findElement(By.id("LastName")).sendKeys("Mahalakshmi");
		driver.findElement(By.id("Email")).sendKeys("mahalakshmi2408@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Mahalakshmi@2006");
		driver.findElement(By.id("ConfirmPassword")).sendKeys("Mahalakshmi@2006");
		driver.findElement(By.id("register-button")).click();
		WebElement reg = driver.findElement(By.xpath("//div[contains(text(),'Your registration completed')]"));
		String actualData = reg.getText();
		String expectedData="Your registration completed";
		Assert.assertEquals(actualData,expectedData);
		driver.quit();
	}
	@Test(dependsOnMethods ="register")
	public void login(){
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.xpath("//a[text()='Log in']")).click();
		driver.findElement(By.id("Email")).sendKeys("mahalakshmi2408@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Mahalakshmi@2006");
		driver.findElement(By.xpath("//input[contains(@class,'login-button')]")).click();
		boolean logout = driver.findElement(By.xpath("//a[text()='Log out']")).isDisplayed();
		Assert.assertTrue(logout);
		driver.quit();
	}
		
}
