package assignments;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import net.bytebuddy.dynamic.scaffold.MethodGraph.Compiler.Default;

public class SauceDemo {
public static void main(String[] args) throws IOException {
	ChromeOptions opts=new ChromeOptions();
	opts.addArguments("--incognito");
	WebDriver driver=new ChromeDriver(opts);
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	FileInputStream fis1=new FileInputStream("./data/commondata.properties");
	Properties p=new Properties();
	p.load(fis1);
	String url = p.getProperty("url2");
	driver.get(url);
	FileInputStream fis2=new FileInputStream("./data/testscript.xlsx");
	Workbook wb = WorkbookFactory.create(fis2);
	int rowIndex = wb.getSheet("MultipleLogin").getLastRowNum();
	for(int i=0;i<=rowIndex;i++) {
		Row row = wb.getSheet("MultipleLogin").getRow(i);
		String un = row.getCell(0).getStringCellValue();
		String pwd = row.getCell(1).getStringCellValue();
		WebElement unTbx = driver.findElement(By.id("user-name"));
		WebElement pwdTbx = driver.findElement(By.id("password"));
		unTbx.sendKeys(un);
		pwdTbx.sendKeys(pwd);
		driver.findElement(By.id("login-button")).click();
String currentUrl = driver.getCurrentUrl();
		if(currentUrl.contains("inventory")) {
			driver.findElement(By.xpath("//button[text()='Open Menu']")).click();
			driver.findElement(By.xpath("//a[text()='Logout']")).click();
			row.createCell(2).setCellValue("Logged In:Pass");
		}else {
			driver.navigate().refresh();
			row.createCell(2).setCellValue("Not logged In:Fail");
		}}
	FileOutputStream fos=new FileOutputStream("./data/testscript.xlsx");
	wb.write(fos);
	wb.close();
	
}
}
