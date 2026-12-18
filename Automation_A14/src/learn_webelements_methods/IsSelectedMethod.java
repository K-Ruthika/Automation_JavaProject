package learn_webelements_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSelectedMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/checkboxes");
		Thread.sleep(2000);
		WebElement checkbox = driver.findElement(By.xpath("//input[@type='checkbox'][1]"));
		Thread.sleep(2000);
        if (checkbox.isSelected())
		{
			System.out.println("Element is selected");
		}
		else 
		{
			System.out.println("Element is not selected");
		}
        driver.quit();
		
  }
}