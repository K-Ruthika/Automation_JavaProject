package handling_frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleFrameAss3 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		driver.findElement(By.xpath("//section[text()='Frames']")).click();
		driver.findElement(By.xpath("//section[text()='iframes']")).click();
		driver.findElement(By.xpath("//a[text()='Multiple iframe']")).click();
		String name = driver.findElement(By.xpath("//*[contains(text(),'Admin@gmail')]")).getText();
		String pwd = driver.findElement(By.xpath("//*[contains(text(),'Password : Admin@1')]")).getText();
		driver.switchTo().frame(0);
		driver.findElement(By.id("email")).sendKeys(name);
		driver.findElement(By.id("password")).sendKeys(pwd);
		driver.findElement(By.id("confirm-password")).sendKeys(pwd);
		driver.findElement(By.xpath("//button[text()='Sign Up']")).click();
		driver.switchTo().parentFrame();
		String name1 = driver.findElement(By.xpath("//*[contains(text(),'Email:SuperAdmin@gmail')]")).getText();
		String pwd1 = driver.findElement(By.xpath("//*[contains(text(),'Password : SuperAdmin@12')]")).getText();
		driver.switchTo().frame(1);
		driver.findElement(By.id("username")).sendKeys(name1);
		driver.findElement(By.id("password")).sendKeys(pwd1);
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		driver.quit();
   }
}
