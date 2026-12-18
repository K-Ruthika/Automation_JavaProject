package generic;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EXEC1 {
	public static void main(String[] args) throws IOException {
		FileUtility f=new FileUtility();
		String url=f.getPropertyData("url1");
	    WebDriver driver=new ChromeDriver();
	    driver.get(url);
//		String email = f.getPropertyData("email");
//		String pwd = f.getPropertyData("password");
		String data=f.getExcelData("sheet1",1, 1);
		String data1=f.getExcelData("sheet1",1,2);
		System.out.println(data);
		System.out.println(data1);
		f.setExcelData("sheet1",4, 6,"Automation");
		f.setExcelData("sheet1",4,7,"Testing");
//		driver.findElement(By.className("ico-login")).click();
//		driver.findElement(By.id("Email")).sendKeys(email);
//		driver.findElement(By.id("Password")).sendKeys(pwd);
}

}
