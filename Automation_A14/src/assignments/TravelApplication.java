package assignments;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TravelApplication {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./data/testscript.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.ksrtc.in/");
		Row row = wb.getSheet("sheet4").getRow(1);
	    String place = row.getCell(0).getStringCellValue();
	    String destination = row.getCell(1).getStringCellValue();
	    String date = row.getCell(2).getStringCellValue();
	    driver.findElement(By.xpath("//span[text()='Select Departure City']")).sendKeys(place,Keys.ENTER);
	    driver.findElement(By.xpath("//span[text()='Select Destination City']")).sendKeys(destination,Keys.ENTER);
	    driver.findElement(By.id("departDate")).sendKeys(date,Keys.ENTER);
	    driver.findElement(By.id("submitSearch")).click();
	    List<WebElement> busName = driver.findElements(By.className("bus--type"));
	    for (WebElement name : busName) {
	    String text = name.getText();
	    System.out.println(text);
	     
			
		}
	    
	}
	
	

}
