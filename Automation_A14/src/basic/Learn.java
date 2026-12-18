package basic;

import org.openqa.selenium.chrome.ChromeDriver;

public class Learn {
	public static void main(String[] args) {
	ChromeDriver driver	= new ChromeDriver();
	driver.get("https://www.facebook.com");
	driver.close();
	}

}
