package methods_of_webdriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class FirstProgram {
public static void main(String[] args) {
ChromeDriver driver = new ChromeDriver();
driver.get("http://www.google.com");
String title = driver.getTitle();
System.out.println("Title of the webpage:" +title);
String url=driver.getCurrentUrl();
System.out.println("URL of the webpage:" +url);
	driver.close();


	
}

}
