package datadriventesting;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class YouTube {
	public static void main(String[] args) throws EncryptedDocumentException, IOException, AWTException, InterruptedException {
		FileInputStream fis1 = new FileInputStream("./data/testscript.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		int rowIndex = wb.getSheet("youtube").getLastRowNum();
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.google.com/");
		driver.findElement(By.xpath("//a[@aria-label='Google apps']")).click();
		driver.switchTo().frame("app");
		WebElement youMusic = driver.findElement(By.xpath("//span[text()='YouTube Music']"));
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true)",youMusic);
		Actions a=new Actions(driver);
		a.contextClick(youMusic).perform();
		Robot r=new Robot();
		r.keyPress(KeyEvent.VK_T);
		Set<String> allWindow = driver.getWindowHandles();
		for(String win:allWindow) {
			driver.switchTo().window(win);
		}
			for(int i=0;i<=rowIndex;i++) {
			driver.findElement(By.xpath("//button[@aria-label='Initiate search']")).click();
			String data = wb.getSheet("youtube").getRow(i).getCell(0).getStringCellValue();
			driver.findElement(By.id("input")).sendKeys(data,Keys.ENTER);
			Thread.sleep(1000);
			driver.navigate().refresh();
			}
			driver.quit();
		}
	}

