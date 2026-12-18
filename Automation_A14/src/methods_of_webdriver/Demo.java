package methods_of_webdriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Demo {
	public static void exec(WebDriver driver) {
		driver.get("https://www.google.com");
		String title=driver.getTitle();
		System.out.println(title);
	}
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		exec(driver);
		WebDriver driver1=new EdgeDriver();
		exec(driver1);
		WebDriver driver2=new FirefoxDriver();
		exec(driver2);
		driver.close();
		
	}
	}

