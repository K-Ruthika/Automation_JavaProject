package handling_mouse_actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
public class HandlingRightClick {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
	driver.get("https://demoapps.qspiders.com/ui/button/buttonRight?sublist=1");
	WebElement ele = driver.findElement(By.xpath("//button[text()='Right Click']"));
	Actions a=new Actions(driver);
	a.contextClick(ele).perform();
	WebElement yes = driver.findElement(By.xpath("//div[text()='Yes']"));
	a.click(yes).perform();
}
}
