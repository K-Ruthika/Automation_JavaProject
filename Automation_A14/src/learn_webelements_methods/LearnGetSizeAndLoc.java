package learn_webelements_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnGetSizeAndLoc {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.xpath("//a[text()='Log in']")).click();
		WebElement emailTbx=driver.findElement(By.xpath("//label[text()='Email:']/../input"));
		Rectangle rect = emailTbx.getRect();
		int h1 = rect.getHeight();
		int w1 = rect.getWidth();
		int x1 = rect.getX();
		WebElement password = driver.findElement(By.xpath("//label[text()='Password:']/../input"));
		Rectangle rect1 = password.getRect();
		int h2 = rect1.getHeight();
		int w2 = rect1.getWidth();
		int x2 = rect1.getX();
		if (h1==h2 && w1==w2) {
			System.out.println("Height and width is same");
		}
		else {
			System.out.println("Height and width is same");
			}
		if (x1==x2) {
			System.out.println("Axis are same");
		}
		else {
			System.out.println("Axis are not same");
			}
		driver.quit();
		}
	}
