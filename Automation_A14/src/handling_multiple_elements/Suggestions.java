package handling_multiple_elements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Suggestions {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		Thread.sleep(2000);
		driver.findElement(By.name("q")).sendKeys("selenium");
		Thread.sleep(2000);
		List<WebElement> allSuggs = driver.findElements(By.xpath("//span[contains(text(),'selenium')]"));
		int count=allSuggs.size();
		System.out.println("Number of Suggestions: "+count);
			for(WebElement sugg:allSuggs) {
				String text = sugg.getText();
				System.out.println(text);
		}
			driver.quit();
	}
}
