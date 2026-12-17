package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class LearnSERE {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("C:/Users/PYSPIDERS-203/Desktop/Basics.html");
	WebElement link = driver.findElement(By.tagName("a"));
	driver.navigate().refresh();
	link.click();
//	driver.navigate().back();
//	link.click();
}
}
