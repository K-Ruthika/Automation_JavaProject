package handling_mouse_actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingClickAndHoldAss1 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://yonobusiness.sbi.bank.in/yonobusinesslogin");
		driver.findElement(By.id("userName")).sendKeys("V.Mahalakshmi");
		driver.findElement(By.id("password")).sendKeys("Maha@1234");
		WebElement pwd = driver.findElement(By.xpath("(//img[contains(@class,'ng-star-inserted')])[2]"));
		Actions a=new Actions(driver);
		a.clickAndHold(pwd).perform();
		Thread.sleep(3000);
		a.release().perform();
		driver.quit();
}
}
