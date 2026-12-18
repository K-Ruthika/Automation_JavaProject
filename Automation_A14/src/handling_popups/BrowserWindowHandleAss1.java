package handling_popups;

import java.time.Duration;
import java.util.Scanner;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserWindowHandleAss1 {
	public static void main(String[] args) throws InterruptedException {
		Scanner sc = new Scanner(System.in);
		System.out.println("Product name");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//*[text()='UI Testing Concepts']")).click();Thread.sleep(1000);
		driver.findElement(By.xpath("//*[text()='Popups']")).click();Thread.sleep(1000);
		driver.findElement(By.xpath("//*[text()='Browser Windows']")).click();Thread.sleep(1000);
		driver.findElement(By.xpath("//*[text()='Multiple Tabs']")).click();
		driver.findElement(By.xpath("//*[text()='Shop Now']")).click();
		Set<String> allWindowAdd=driver.getWindowHandles();
		for (String allWindow : allWindowAdd) {
			driver.switchTo().window(allWindow);
			String title=driver.getTitle();
			if(title.contains("Luxury Watch")){
				break;
			}
		}
		driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();
		sc.close();
}
}