<<<<<<< HEAD
package handling_popups;

import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintTitleOfBothWindows {
	public static void main(String[] args) throws InterruptedException  {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demo.automationtesting.in/Windows.html");
		driver.findElement(By.xpath("//a[contains(text(),'Seperate Windows')]")).click();
		driver.findElement(By.className("btn-primary")).click();
		Set<String> allWindowId=driver.getWindowHandles();
		for (String windowId : allWindowId) {
			driver.switchTo().window(windowId);
			System.out.println(driver.getTitle());Thread.sleep(2000);
			driver.quit();
		}
	}

}
=======
package handling_popups;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintTitleOfBothWindows {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("https://demo.automationtesting.in/Windows.html");
driver.findElement(By.xpath("//a[contains(text(),'Seperate Windows')]")).click();
	driver.findElement(By.className("btn-primary")).click();
	Set<String> allWindowId = driver.getWindowHandles();
	for (String windowId : allWindowId) {
		driver.switchTo().window(windowId);
		System.out.println(driver.getTitle());Thread.sleep(2000);
		driver.close();
	}
}
}
>>>>>>> branch 'master' of https://github.com/K-Ruthika/Automation_JavaProject.git
