package handling_popups;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HandlingNotificationPopup {
public static void main(String[] args) {
	ChromeOptions opts=new ChromeOptions();
//opts.addArguments("--disable-notifications");//It will block notifications
//opts.addArguments("--start-maximized");//It will launch browser in maximized state
//opts.addArguments("--headless");//It will launch browser in hidden mode
opts.addArguments("--incognito");//It will launch browser in incognito settings
opts.addArguments("--disable-notifications","--start-maximized","--incognito");
	WebDriver driver=new ChromeDriver(opts);
//	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("https://www.yatra.com/");
System.out.println(driver.getTitle());
}
}
