package testscripts;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(basics.ListenerImplementation.class)
public class PaymentModule extends BaseClass{
	@Test(groups = "SmokeTest")
public void cashOnDelivery() {
	driver.findElement(By.id("topcartlink")).click();
	Reporter.log("cashOnDelivery",true);
}
	@Test(groups = "Regression")
public void netBanking() {
	driver.findElement(By.id("topcartlink")).click();
	Reporter.log("netBanking",true);
}
	@Test(groups = "Regression")
public void payLater() {
	driver.findElement(By.id("topcartlink")).click();
	Reporter.log("payLater",true);
}

}
