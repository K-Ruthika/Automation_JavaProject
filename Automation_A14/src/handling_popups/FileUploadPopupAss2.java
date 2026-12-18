package handling_popups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FileUploadPopupAss2 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//*[text()='UI Testing Concepts']")).click();Thread.sleep(1000);
		driver.findElement(By.xpath("//*[text()='Popups']")).click();Thread.sleep(1000);
		driver.findElement(By.xpath("//section[text()='File Uploads']")).click();Thread.sleep(1000);
		driver.findElement(By.id("fullName")).sendKeys("Maha");Thread.sleep(1000);
		driver.findElement(By.id("emailId")).sendKeys("maha12345@gmail.com");Thread.sleep(1000);
		driver.findElement(By.id("password")).sendKeys("Maha@22222");Thread.sleep(1000);
		driver.findElement(By.id("mobile")).sendKeys("9876543210");Thread.sleep(1000);
		WebElement cityName = driver.findElement(By.id("city"));Thread.sleep(1000);
		Select s=new Select(cityName);
		s.selectByValue("bg");
		driver.findElement(By.id("resume")).sendKeys("‪C://Users//ELCOT//Desktop//V.Mahalakshmi.pdf");
		WebElement skill = driver.findElement(By.xpath("//select[contains(@class,'MuiNativeSelect-select MuiNativeSelect')]"));Thread.sleep(1000);
		Select s1=new Select(skill);Thread.sleep(1000);
		s1.selectByIndex(0);
		s1.selectByValue("CSS");
		s1.selectByVisibleText("Javascript");
		driver.findElement(By.id("alert")).click();Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='Create Profile']")).click();
		driver.quit();
		
		
	}

}
