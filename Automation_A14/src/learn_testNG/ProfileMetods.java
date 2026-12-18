package learn_testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class ProfileMetods{
	@Test
    public void createProfile() {
       Reporter.log("createProfile",true);
	}
	@Test(dependsOnMethods="createProfile")
    public void editProfile() {
       Reporter.log("editProfile",true);
	}
	@Test
    public void blockProfile() {
       Reporter.log("blockProfile",true);
	}

}
