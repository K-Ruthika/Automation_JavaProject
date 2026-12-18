package synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DemoWebShop {
	public static void main(String[] args) {
     WebDriver driver=new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
     driver.get("https://demowebshop.tricentis.com/");
     driver.findElement(By.xpath("//a[text()='Log in']")).click();
     driver.findElement(By.id("Email")).sendKeys("admin1234@email.com");
     driver.findElement(By.id("Password")).sendKeys("12345678");
     driver.findElement(By.xpath("//input[@class='button-1 login-button']")).click();
	 driver.findElement(By.xpath("//a[contains(text(),'Books')]")).click();
     WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
     wait.until(ExpectedConditions.titleContains("Books"));
     String url = driver.getCurrentUrl();
	 System.out.println(url);
	 driver.findElement(By.xpath("(//input[@value='Add to cart'])[1]")).click();
	 driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
	 WebElement price=driver.findElement(By.xpath("//span[contains(text(),'Total:')]/../../td[2]/span/span/strong"));
	 String text = price.getText();
	 
	 System.out.println(text);
	 driver.quit();


    }
}