package handling_dropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownAss1 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("file:///C:/Users/ELCOT/Desktop/colour.html");
		WebElement colourAdd = driver.findElement(By.id("Colour"));
		Select s=new Select(colourAdd);
		s.selectByIndex(5);
		Thread.sleep(2000);
		s.selectByValue("8");
		Thread.sleep(2000);
		s.selectByVisibleText("Blue");
		Thread.sleep(2000);
		s.selectByContainsVisibleText("Red");
		driver.quit();
	}

}
