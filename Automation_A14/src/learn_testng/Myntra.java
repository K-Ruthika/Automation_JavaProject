package learn_testng;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Myntra {
	WebDriver driver;
	@Test
public void addToCart() throws InterruptedException {
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("https://www.myntra.com/");
	driver.findElement(By.className("desktop-searchBar"))
.sendKeys("Shoes"+Keys.ENTER);
	driver.findElement(By.className("img-responsive")).click();
Set<String> allWindowID = driver.getWindowHandles();
for (String windowID : allWindowID) {
	driver.switchTo().window(windowID);
}
driver.findElement(By.xpath
("//p[@class='size-buttons-unified-size' and text()='12']")).click();
driver.findElement(By.xpath("//*[text()='ADD TO BAG']")).click();
boolean res = driver.findElement(By.xpath("//p[text()='Added to bag']")).isDisplayed();
SoftAssert s=new SoftAssert();
s.assertTrue(res);
Thread.sleep(5000);
s.assertAll();
}
	@Test(dependsOnMethods = "addToCart")
public void removeFromCart() throws InterruptedException {
	driver.findElement(By.xpath("//span[text()='GO TO BAG']")).click();
	driver.findElement(By.xpath("//button[text()='REMOVE']")).click();
}
}
