package handling_mouse_actions;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightAndDoubleClickAss2 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		
		WebElement click1 = driver.findElement(By.xpath("//span[text()='right click me']"));
        Actions a=new Actions(driver);
        a.contextClick(click1).perform();
        driver.findElement(By.xpath("//span[text()='Delete']")).click();Thread.sleep(2000);
        Alert al=driver.switchTo().alert();
        System.out.println("Right clik alert message:"+al.getText());
        al.accept();
        
        WebElement click2 = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
        a.doubleClick(click2).perform();
        Alert al1=driver.switchTo().alert();Thread.sleep(2000);
        System.out.println("Duble clik alert message:"+al1.getText());
        al1.accept();
        
}
}
