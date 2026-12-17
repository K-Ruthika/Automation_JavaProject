package learn_testng;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;
public class LearnScreenshot {
	@Test(enabled = false,invocationCount = 0)
public void screenshot() throws InterruptedException, IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.youtube.com");
		TakesScreenshot ts=(TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest=new File("./screenshots/youtube.png");
		FileHandler.copy(src, dest);
		driver.quit();
	}@Test
public void elementScreenshot() throws IOException, InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("https://open.spotify.com/");
	Thread.sleep(10000);
WebElement track = driver.findElement(By.xpath("(//div[contains(@aria-labelledby,'title-spotify:track')])[2]"));
File src = track.getScreenshotAs(OutputType.FILE);
File dest=new File("./screenshots/spotify.png");
FileHandler.copy(src, dest);
driver.quit();
}
}
