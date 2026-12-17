package handling_disabled_elements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DisabledElements {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("file:///C:/Users/PYSPIDERS-203/Desktop/HTML/Demo.html");
	driver.findElement(By.id("first")).sendKeys("Virat");
//	driver.findElement(By.id("last")).sendKeys("Kohli");
	JavascriptExecutor js=(JavascriptExecutor) driver;
	js.executeScript("document.getElementById('last').value='Kohli'");
}
}
