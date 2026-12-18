package learn_testscripts;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class PaymentModule extends BaseClass{
	 @Test(groups ="SmokeTesting")
	  public void cashOnDelivery() {
		  Reporter.log("Cash on delivery",true);
	  }
	  @Test(groups ="Regression")
	  public void netBanking() {
		  Reporter.log("Net Banking",true);
	 }
	  @Test(groups ="Regression")
	  public void payLater() {
		  Reporter.log("Pay later",true);
	  }
	}
	 

