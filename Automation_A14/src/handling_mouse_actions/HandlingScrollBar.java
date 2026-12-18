package handling_mouse_actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingScrollBar {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("https://www.selenium.dev/downloads/");
	Actions a=new Actions(driver);
	a.scrollByAmount(0, 5000).perform();
	a.scrollByAmount(0, -2000).perform();
	WebElement target = driver.findElement(By.xpath("//h2[text()='Source Code']"));
	a.scrollToElement(target).perform();
}
}
