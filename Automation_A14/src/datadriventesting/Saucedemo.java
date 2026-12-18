package datadriventesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Saucedemo {
		public static void main(String[] args) throws IOException, InterruptedException {
			ChromeOptions opts=new ChromeOptions();
			WebDriver driver=new ChromeDriver(opts);
			opts.addArguments("--incognito");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			FileInputStream fis = new FileInputStream("./data/commondata.properties");
			Properties p = new Properties();
			p.load(fis);
			String url = p.getProperty("url");
			driver.get(url);
			FileInputStream fis1 = new FileInputStream("./data/testscript.xlsx");
			Workbook wb = WorkbookFactory.create(fis1);
			int rowIndex = wb.getSheet("Sheet3").getLastRowNum();
			for(int i=0;i<=rowIndex;i++) {
				Row row = wb.getSheet("sheet3").getRow(i);
			    String un = row.getCell(0).getStringCellValue();
			    String pwd = row.getCell(1).getStringCellValue();
			    WebElement username = driver.findElement(By.id("user-name"));
			    WebElement password = driver.findElement(By.id("password"));
			    username.sendKeys(un);
			    password.sendKeys(pwd);
			    driver.findElement(By.id("login-button")).click();
				String currentUrl = driver.getCurrentUrl();
				if(currentUrl.contains("inventory")) {
					driver.findElement(By.xpath("//button[text()='Open Menu']")).click();
					driver.findElement(By.xpath("//a[text()='Logout']")).click();
					row.createCell(2).setCellValue("Logged In:Pass");
				}else {
					driver.navigate().refresh();
					row.createCell(2).setCellValue("Logged In:Fail");
				}
			}
                 FileOutputStream fos=new FileOutputStream("./data/testscript.xlsx");
                 wb.write(fos);
                 wb.close();
	}

}
