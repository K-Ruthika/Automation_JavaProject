package learn_testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Instagram {
	//The test should be executed within 10 seconds
	@Test(priority = 2,dependsOnMethods = "signUp",timeOut = 10000)
public void login() {
//	Assert.fail();
	Reporter.log("Login",true);
}
	@Test(priority = 1,invocationCount = 3,threadPoolSize = 3)
public void signUp() {
//	Assert.fail();//It will fail the test method
	Reporter.log("Sign Up",true);
}
	@Test(priority = 0,enabled=true,invocationCount = 3,dependsOnMethods = {"signUp","login"})
public void addStory() {//priority=0
	Reporter.log("Add story",true);
}
}
