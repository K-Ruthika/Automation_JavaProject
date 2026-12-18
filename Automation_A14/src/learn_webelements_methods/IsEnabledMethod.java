package learn_webelements_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnabledMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//p[text()='User Management']")).click();
		Thread.sleep(2000);
		boolean result = driver.findElement(By.id("username")).isEnabled();
		if (result==true) {
			System.out.println("Element is enabled");
			}
		else {
			System.out.println("Element is disabled");
		}
		driver.quit();
		}

}
