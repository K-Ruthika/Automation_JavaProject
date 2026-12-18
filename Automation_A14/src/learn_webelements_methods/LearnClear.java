package learn_webelements_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnClear {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://in.bookmyshow.com/explore/home/bengaluru");
		WebElement searchBox=driver.findElement(By.xpath("//span[text()='Search for Movies, Events, Plays, Sports and Activities']"));
		searchBox.click();
	}

}
