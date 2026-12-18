package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewLocators {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/ELCOT/Desktop/demo.html");
		driver.findElement(By.linkText("Qspiders")).click();
		driver.navigate().back();
		driver.findElement(By.partialLinkText("Google")).click();
		driver.quit();
		
		
		
	}

}
