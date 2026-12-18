package handling_multiple_elements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AllSuggestions {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone");
		Thread.sleep(2000);
		List<WebElement> allSuggs = driver.findElements(By.xpath("//div[contains(text(),'iphone')]"));
		int count=allSuggs.size();
		System.out.println("Number of Suggestions: "+count);
			for(WebElement sugg:allSuggs) {
				String text = sugg.getText();
				System.out.println(text);
		}
			allSuggs.get(count-2).click();
		driver.quit();
	}

}
