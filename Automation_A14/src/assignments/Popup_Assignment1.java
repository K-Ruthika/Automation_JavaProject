package assignments;

import java.awt.AWTException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Popup_Assignment1 {
	public static void main(String[] args) throws AWTException {
		ChromeOptions opts=new ChromeOptions();
		opts.addArguments("--disable-notifications");
		WebDriver driver=new ChromeDriver(opts);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.pib.gov.in/index.aspx?reg=48&lang=1");
		driver.switchTo().alert().accept();
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0,document.body.scrollHeight);");
		driver.findElement(By.xpath("//a[text()='Ministry of Education']")).click();
		driver.switchTo().alert().accept();
		Set<String>child=driver.getWindowHandles();
		for (String window:child) {
			driver.switchTo().window(window);
		}
		System.out.println(driver.getTitle());
		driver.quit();
	}

}
