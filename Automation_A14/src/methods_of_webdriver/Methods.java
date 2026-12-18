package methods_of_webdriver;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Methods {
public static void exce(WebDriver driver)throws InterruptedException {
			driver.get("https://www.Zomato.com");
			Thread.sleep(2000);
			driver.navigate().to("https://www.Instagram.com");
			Thread.sleep(2000);
			driver.navigate().back();
			Thread.sleep(2000);
			driver.navigate().forward();
			Thread.sleep(2000);
			driver.navigate().refresh();
			Thread.sleep(2000);
			System.out.println("Size of the browser:" +driver.manage().window().getSize());
			Thread.sleep(2000);
			System.out.println("Position of the browser:" +driver.manage().window().getPosition());
			Thread.sleep(2000);
			driver.manage().deleteAllCookies();
			Thread.sleep(2000);
			driver.manage().window().fullscreen();
			Thread.sleep(2000);
			driver.manage().window().setSize(new Dimension(500,400));
			Thread.sleep(2000);
			driver.manage().window().setPosition(new Point(500,400));
			Thread.sleep(2000);
			String expectedTitle = "Instagram";
			String expectedUrl = "https://www.instagram.com/";

			if (driver.getTitle().equals(expectedTitle)
			        && driver.getCurrentUrl().equals(expectedUrl)) {

			    System.out.println("Webpage verified");

			} else {

			    System.out.println("Webpage not verified");
			}
			Thread.sleep(2000);
			driver.quit();
			
		}
		public static void main(String[] args) throws InterruptedException {
			WebDriver driver = new ChromeDriver();
			exce(driver);
			WebDriver driver1 = new EdgeDriver();
			exce(driver1);
			WebDriver driver2 = new FirefoxDriver();
			exce(driver2);
			
		}
}

			
			
			



