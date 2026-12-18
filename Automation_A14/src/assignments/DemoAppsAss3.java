package assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class DemoAppsAss3 {
	@Test
	public void title(){
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/");
		String actualTitle =driver.getTitle();
	    boolean expectedTitle = actualTitle.contains("DemoApps");
		Assert.assertTrue(expectedTitle);
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		
		String actualurl = driver.getCurrentUrl();
		boolean expectedurl = actualurl.contains("ui");
		Assert.assertTrue(expectedurl);
		
		driver.findElement(By.xpath("//li[text()='Disabled']")).click();
		boolean name = driver.findElement(By.id("name")).isEnabled();
		SoftAssert s=new SoftAssert();
		s.assertFalse(name);
		
		driver.findElement(By.xpath("//a[text()=' Login Now']")).click();
		String actualUrl = driver.getCurrentUrl();
		boolean expectedUrl = actualUrl.contains("login");
	     s.assertTrue(expectedUrl);
		driver.quit();
		s.assertAll();
		
	}
}
