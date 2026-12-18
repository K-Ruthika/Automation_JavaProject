
package handling_popups;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintTitleOfWindows {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//*[text()='UI Testing Concepts']")).click();Thread.sleep(1000);
		driver.findElement(By.xpath("//*[text()='Popups']")).click();Thread.sleep(1000);
		driver.findElement(By.xpath("//*[text()='Browser Windows']")).click();Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='view more'])[1]")).click();Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='view more'])[2]")).click();Thread.sleep(1000);
		Set<String> allWindows=driver.getWindowHandles();
		for (String all : allWindows) {
			driver.switchTo().window(all);
			System.out.println(driver.getTitle());
			driver.close();
		}
}
}
