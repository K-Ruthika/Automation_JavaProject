package learn_webelements_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnGetMethods {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement btn=driver.findElement(By.xpath("//span[text()='Log in']"));
		String tagName=btn.getTagName();
		String text=btn.getText();
        String value=btn.getAttribute("class");
        String color = btn.getCssValue("color");
        System.out.println("Tagname of the element: "+tagName);
        System.out.println("Tag text of the element: "+text);
        System.out.println("Attribute valu of the emement: "+value);
	    System.out.println("CSS value of the element: "+color);
	    driver.quit();
		
		
	}

}
