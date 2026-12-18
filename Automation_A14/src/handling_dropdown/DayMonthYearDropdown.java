package handling_dropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DayMonthYearDropdown {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("file:///C:/Users/ELCOT/Desktop/webcode.html");
		WebElement day=driver.findElement(By.id("day"));
		Select s=new Select(day);
		Thread.sleep(2000);
		s.selectByIndex(23);
		WebElement month=driver.findElement(By.id("month"));
		Select s1=new Select(month);
		Thread.sleep(2000);
		s1.selectByValue("8");
		WebElement year=driver.findElement(By.id("year"));
		Select s2=new Select(year);
		Thread.sleep(2000);
		s2.selectByVisibleText("2006");
		driver.quit();
	}

}
