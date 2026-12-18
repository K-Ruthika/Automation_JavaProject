package handling_popups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFileDownload {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("https://demoapps.qspiders.com/ui/download?sublist=0");
	driver.findElement(By.xpath("//*[@placeholder='Enter text here']"))
	.sendKeys("We want holidays");Thread.sleep(2000);
driver.findElement(By.xpath
("//*[text()='Download' and @id='downloadButton']")).click();
Thread.sleep(2000);
}
}
