package learn_testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo {// test class
	@Test // Test methods--test annotated method
	public void demoA() {
		Reporter.log("hello world");//It will print only in the report
//		Reporter.log("hello world",false);
	}
	@Test
	public void demoC() {
		System.out.println("hi world");//It will print only in the console
	}
	@Test
	public void demoB() {
		Reporter.log("Bye world",true);//it will print both on console & report
	}
	
}
