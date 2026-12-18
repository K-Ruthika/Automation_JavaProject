package handling_frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleFrame {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("file:///C:/Users/PYSPIDERS-203/Desktop/HTML/Instagram.html");
	driver.switchTo().frame(0);
	String email = driver.findElement(By.tagName("h4")).getText();
	String pwd=driver.findElement(By.tagName("h5")).getText();
	driver.switchTo().parentFrame();
	driver.switchTo().frame(1);
	driver.findElement(By.id("username")).sendKeys(email);
	driver.findElement(By.id("password")).sendKeys(pwd);
}
}
