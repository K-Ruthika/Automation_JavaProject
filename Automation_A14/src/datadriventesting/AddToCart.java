package datadriventesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class AddToCart {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./data/testscript.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int rowIndex = wb.getSheet("Saucedemo").getLastRowNum();
		for(int i=1;i<=rowIndex;i++) {
			Row row = wb.getSheet("Saucedemo").getRow(i);
			String un = row.getCell(0).getStringCellValue();
			String pwd = row.getCell(1).getStringCellValue();
			String productName= row.getCell(2).getStringCellValue();
			String fn = row.getCell(3).getStringCellValue();
			String ln = row.getCell(4).getStringCellValue();
			String postalCode = row.getCell(5).getStringCellValue();
			String price= row.getCell(6).getStringCellValue();
			ChromeOptions opts=new ChromeOptions();
			opts.addArguments("--incognito");
			WebDriver driver=new ChromeDriver(opts);
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			driver.get("https://www.saucedemo.com/");
			driver.findElement(By.id("user-name")).sendKeys(un);
			driver.findElement(By.id("password")).sendKeys(pwd);
			driver.findElement(By.id("login-button")).click();
			driver.findElement(By.xpath("//div[text()='"+productName+"']")).click();
			driver.findElement(By.id("add-to-cart")).click();
			driver.findElement(By.className("shopping_cart_link")).click();
			driver.findElement(By.id("checkout")).click();
			driver.findElement(By.id("first-name")).sendKeys(fn);
			driver.findElement(By.id("last-name")).sendKeys(ln);
			driver.findElement(By.id("postal-code")).sendKeys(postalCode);
			driver.findElement(By.id("continue")).click();
			String actualPrice = driver.findElement(By.className("inventory_item_price")).getText();
			if(actualPrice.equals(price)) {
				driver.findElement(By.id("finish")).click();
				String text = driver.findElement(By.className("complete-header")).getText();
				System.out.println(text);
			    row.createCell(7).setCellValue(text);
			}else {
				row.createCell(7).setCellValue("It is not logged in");
			}
            driver.quit();			
		}
		FileOutputStream fos=new FileOutputStream("./data/testscript.xlsx");
		wb.write(fos);
		wb.close();
	}
}
