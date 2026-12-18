package handling_dropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DemoshopDropdown {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
		WebElement code = driver.findElement(By.id("country_code"));
		Select s=new Select(code);
		Thread.sleep(2000);
		s.selectByIndex(0);
		WebElement phone = driver.findElement(By.id("phone"));
		phone.sendKeys("9442778604");
		Thread.sleep(2000);
		driver.findElement(By.id("female")).click();
		WebElement country = driver.findElement(By.xpath("//select[contains(@id,'select3')]"));
		Select s1=new Select(country);
		Thread.sleep(2000);
		s1.selectByValue("India");
		WebElement state = driver.findElement(By.xpath("//select[contains(@id,'select5')]"));
		Select s2=new Select(state);
		Thread.sleep(2000);
		s2.selectByVisibleText("Tamil Nadu");
		WebElement city=driver.findElement(By.xpath("(//select[contains(@class,'border')])[5]"));
		Select s3=new Select(city);
		Thread.sleep(2000);
		s3.selectByVisibleText("Krishnagiri");
		WebElement product=driver.findElement(By.xpath("//select[contains(@id,'select7')]"));
		Select s4=new Select(product);
		Thread.sleep(2000);
		s4.selectByIndex(2);
		driver.quit();
		
		
	}
}
