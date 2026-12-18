package learn_testNG;


import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo {
	@Test //Test methods--test annotated method
	public void demoA(){
		//System.out.println("Hello World");
		Reporter.log("Hello World");
	}
	@Test
	public void demoB(){
		//System.out.println("Hii World");
		Reporter.log("Hii World",true);
	}
	@Test
	public void demoC(){
		//System.out.println("Bye World");
		Reporter.log("Bye World");
		}
}
