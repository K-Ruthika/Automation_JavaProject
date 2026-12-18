package handling_dropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultipleDropdown {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("file:///C:/Users/ELCOT/Desktop/team.html");
		WebElement player= driver.findElement(By.id("player"));
		Thread.sleep(1000);
         Select s=new Select(player);
         Thread.sleep(1000);
         s.selectByIndex(4);
         Thread.sleep(1000);
         s.selectByValue("D");
         Thread.sleep(1000);
         s.selectByVisibleText("Rahul");
         Thread.sleep(1000);
         s.selectByContainsVisibleText("Rohith");
         Thread.sleep(1000);
         
//         s.deselectByIndex(2);
//         Thread.sleep(1000);
//         s.deselectByValue("E");
//         Thread.sleep(1000);
//         s.deselectByVisibleText("Rohithsharma");
//         Thread.sleep(1000);
//         s.deSelectByContainsVisibleText("Dho");
//         Thread.sleep(1000);
//         s.deselectAll();
//         Thread.sleep(1000);
         
         WebElement firstEle = s.getFirstSelectedOption();
         System.out.println(firstEle.getText());
         List<WebElement> allSelOptions = s.getAllSelectedOptions();
         for(int i=0;i<allSelOptions.size();i++) {
        	 WebElement selOptions=allSelOptions.get(i);
        	 String text=selOptions.getText();
        	 System.out.println(text);
         }
         List<WebElement> allOptions = s.getOptions();
         for(WebElement options:allOptions) {
        	 String text=options.getText();
        	 System.out.println(text);
         }
        	 boolean result=s.isMultiple();
        	 if(result==true) {
        		 System.out.println("Dropdown is multi select");
        	 }else {
        		 System.out.println("Dropdoun is sigle select");
         }
        	 driver.quit();
}
}
