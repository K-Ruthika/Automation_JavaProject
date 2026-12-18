package handling_popups;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShoppersStackAss2 {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.shoppersstack.com/");
		driver.findElement(By.id("loginBtn")).click();
		driver.findElement(By.id("Email")).sendKeys("playwrightautomation1234@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Playwright@987");
		driver.findElement(By.id("Login")).click();
		driver.findElement(By.xpath("(//div[contains(@class,'Product')])[32]")).click();
		String cost = driver.findElement(By.xpath("//span[text()='900']")).getText();
		System.out.println(cost);
		String name = driver.findElement(By.xpath("//h2[text()='vivo']")).getText();
		driver.findElement(By.id("compare")).click();
		Set<String> allWindowAdd=driver.getWindowHandles();
		for (String allWindow : allWindowAdd) {
			driver.switchTo().window(allWindow);
		}
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys(name);
	}
}