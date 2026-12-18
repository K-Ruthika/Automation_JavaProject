package handling_javascriptexecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptMethods {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("file:///C:/Users/ELCOT/Desktop/signup.html");
		driver.findElement(By.id("username")).sendKeys("Mahalakshmi");
		JavascriptExecutor js = (JavascriptExecutor)driver;Thread.sleep(1000);
		js.executeScript("document.getElementById('password').value='Maha@1234'");Thread.sleep(1000);//send values to disabled element
		js.executeScript("document.getElementById('username').value=''");Thread.sleep(1000);//clear the value
		WebElement pwd = driver.findElement(By.id("password"));
		js.executeScript("arguments[0].removeAttribute('disabled');",pwd);Thread.sleep(1000);//making element enable
		driver.navigate().to("https://www.selenium.dev/");
		WebElement github = driver.findElement(By.xpath("//h4[text()='Selenium Grid']"));
		js.executeScript("arguments[0].scrollIntoView(true);",github);//scroll till required element
		WebElement downloads = driver.findElement(By.xpath("//span[text()='Downloads']"));
		js.executeScript("arguments[0].click();",downloads);//click element
		js.executeScript("window.scrollBy(0,500);");//scroll by amount of pixel
		Thread.sleep(1000);
		js.executeScript("window.scrollTo(0,document.body.scrollHeight);");//scroll till last pixel
		System.out.println(js.executeScript("return document.title"));//get the title 
		System.out.println(js.executeScript("return document.URL"));//get the current URL
		driver.quit();
	}

}
