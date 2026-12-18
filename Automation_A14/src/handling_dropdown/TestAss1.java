package handling_dropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class TestAss1 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.freshersworld.com/");
		driver.findElement(By.xpath("//span[text()='REGISTER NOW']")).click();
		driver.findElement(By.id("firstname")).sendKeys("V.Mahalakshmi");Thread.sleep(2000);
		driver.findElement(By.id("email")).sendKeys("mahalakshmisatya2006@gmail.com");
		driver.findElement(By.id("mobile")).sendKeys("9442778640");
		WebElement name = driver.findElement(By.id("course"));
		Select s=new Select(name);
		s.selectByVisibleText("BE/B.Tech");
		WebElement branchName = driver.findElement(By.id("branch"));
		Select s1=new Select(branchName);
		s1.selectByValue("210");
		driver.findElement(By.xpath("(//input[contains(@id,'hasWork')])[1]")).click();
		WebElement role=driver.findElement(By.id("prefer_role"));
		Select s2=new Select(role);
		s2.selectByValue("80");
		WebElement location=driver.findElement(By.xpath("//span[text()='Select locations']"));
		Select s3=new Select(location);
		s3.selectByValue("30");
		driver.findElement(By.xpath("//input[text()=' Allow Freshersworld to send notifications']")).click();
		driver.findElement(By.id("submitRegister")).click();
		
		
		
		
		
		
}
}
