package handling_popups;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChildWindow {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("http://secure.indeed.com/");
	driver.findElement(By.id("apple-signin-button")).click();
	String parentWID = driver.getWindowHandle();
	System.out.println("Parent address: "+parentWID);
	Set<String> allWindowId = driver.getWindowHandles();
	for(String windowId:allWindowId) {
		driver.switchTo().window(windowId);
	}
	System.out.println(driver.getTitle());
	driver.quit();
}
}
