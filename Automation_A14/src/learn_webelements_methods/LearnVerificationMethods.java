package learn_webelements_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnVerificationMethods {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(5000);
		 boolean result = driver.findElement(By.xpath("//div[text()='My Profile']")).isDisplayed();
		 if (result==true) {
			 System.out.println("Element is displayed");
		 }
			 else {
				 System.out.println("Element is not displayed");
			}
		 driver.quit();
			
		}
		
	}


