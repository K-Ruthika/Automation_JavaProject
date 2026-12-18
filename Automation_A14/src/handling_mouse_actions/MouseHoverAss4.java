package handling_mouse_actions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverAss4 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
        driver.findElement(By.xpath("//section[text()='Mouse Actions']")).click();
        driver.findElement(By.xpath("//section[text()='Mouse Hover']")).click();
        driver.findElement(By.xpath("//a[text()='Ratings']")).click();
        List<WebElement> stars = driver.findElements(By.xpath("//*[contains(@class,'Rating cursor-pointer')]"));
        Actions a=new Actions(driver);
        WebElement selectedStar = stars.get(3);
        a.moveToElement(selectedStar).click().perform();
        System.out.println("Slected stars:4");Thread.sleep(2000);
        driver.findElement(By.xpath("//textarea[@placeholder='Description']")).sendKeys("Good product");
        driver.findElement(By.xpath("//button[text()='Submit']")).click();
        driver.quit();
        
}
}