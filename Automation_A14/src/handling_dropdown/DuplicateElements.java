package handling_dropdown;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DuplicateElements {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("file:///C:/Users/ELCOT/Desktop/team.html");
		WebElement player= driver.findElement(By.id("player"));
		Select s=new Select(player);
		List<WebElement> option = s.getOptions();
		List<String>elements=new ArrayList<String>();
		for(WebElement opt:option) {
			String text=opt.getText();
			elements.add(text);
		}
		System.out.println(elements);
		boolean b[]=new boolean[elements.size()];
		for(int i=0;i<elements.size();i++) {
			int count=0;
			if (b[i]==false) {
				for(int j=i+1;j<elements.size();j++) {
					if(elements.get(i).equals(elements.get(i))) {
						count++;
						b[j]=true;
					}
				}
				if(count>0) {
					System.out.println(elements.get(i));
			}
		}
		
		}
	}
}




