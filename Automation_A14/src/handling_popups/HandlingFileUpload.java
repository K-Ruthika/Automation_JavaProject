package handling_popups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFileUpload {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
driver.get("file:///C:/Users/PYSPIDERS-203/Desktop/Naukri.html");
Thread.sleep(2000);
driver.findElement(By.id("resume"))
.sendKeys("C:\\Users\\PYSPIDERS-203\\Desktop\\Resume.txt");
}
}
