package learn_webelements_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeys {
	public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoapps.qspiders.com/");
        driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
        Thread.sleep(2000);
        WebElement name = driver.findElement(By.id("name"));
        WebElement email = driver.findElement(By.id("email"));
        name.sendKeys("Virat");
        Thread.sleep(2000);
        name.sendKeys(Keys.CONTROL+"a");
        name.sendKeys(Keys.CONTROL+"c");
        email.sendKeys(Keys.CONTROL+"v");
        driver.findElement(By.xpath("//button[text()='Register']")).submit();
        driver.quit();

    }
}


