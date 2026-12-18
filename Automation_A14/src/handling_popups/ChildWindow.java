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
		driver.get("https://secure.indeed.com/");
		driver.findElement(By.id("apple-signin-button")).click();
		String parentId=driver.getWindowHandle();
		System.out.println("Parent address:" +parentId);
		Set<String> allWindoId=driver.getWindowHandles();
		for (String windowId : allWindoId) {
			driver.switchTo().window(windowId);
		}
		System.out.println(driver.getTitle());
		driver.quit();
	}

}
