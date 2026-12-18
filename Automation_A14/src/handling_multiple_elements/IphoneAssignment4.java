package handling_multiple_elements;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IphoneAssignment4 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		WebElement searchBox=driver.findElement(By.name("q"));
		Thread.sleep(2000);
		searchBox.sendKeys("iphone 14 pro max");
		searchBox.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		List<WebElement> mobileName = driver.findElements(By.xpath("//div[contains(@class,'RG5Slk')]"));
		int count = mobileName.size();
		System.out.println("Total no of Mobile: " + count);
		System.out.println();
		System.out.println("Mobile name: ");
		for(WebElement name:mobileName) {
			System.out.println(name.getText());
		}
		List<WebElement> mobilePrice = driver.findElements(By.xpath("//div[contains(@class,'hZ3P6w DeU9vF')]"));
		System.out.println();
		System.out.println("Mobile price: ");
		for(WebElement cost:mobilePrice) {
			System.out.println(cost.getText());
			Thread.sleep(2000);
		}
		driver.quit();
	}
}
		
