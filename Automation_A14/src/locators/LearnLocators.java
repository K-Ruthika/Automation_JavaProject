package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnLocators {
public static void main(String[] args) {
			WebDriver driver=new ChromeDriver();
			driver.get("https://demowebshop.tricentis.com/");
			WebElement register=driver.findElement(By.className("ico-register"));
			register.click();
			WebElement gender=driver.findElement(By.id("gender-female"));
			gender.click();
			WebElement firstName=driver.findElement(By.id("FirstName"));
			firstName.sendKeys("Chhota");
			WebElement lastName=driver.findElement(By.id("LastName"));
			lastName.sendKeys("Bheem");
			driver.findElement(By.id("Email")).sendKeys("chotabeem@gmail.com");
			
			driver.quit();
			

}
}
