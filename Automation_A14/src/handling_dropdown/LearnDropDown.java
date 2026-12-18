package handling_dropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class LearnDropDown {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("file:///C:/Users/ELCOT/Desktop/movies.html");
		WebElement movie = driver.findElement(By.id("movies"));
		Select s=new Select(movie);
		s.selectByIndex(3);
		Thread.sleep(2000);
		s.selectByValue("6");
		Thread.sleep(2000);
		s.selectByVisibleText("Animation");
		Thread.sleep(2000);
		s.selectByContainsVisibleText("Dev");
		driver.quit();

}
}
