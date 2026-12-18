package assignments;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class InstagramAss1 {
	@Test
	public void title() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.instagram.com/");
		String actualTitle = driver.getTitle();
		String expectedTitle = "Instagram";
		Assert.assertEquals(actualTitle,expectedTitle);
	}
	@Test
	public void url() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.instagram.com/");
		String actualurl = driver.getCurrentUrl();
		String expectedurl = "https://www.instagram.com/";
		SoftAssert s=new SoftAssert();
		s.assertEquals(actualurl,expectedurl);
		driver.quit();
		s.assertAll();
	}	
}
