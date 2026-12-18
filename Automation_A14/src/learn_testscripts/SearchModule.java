package learn_testscripts;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class SearchModule extends BaseClass {
  @Test(groups ="SmokeTesting")
  public void searchProduct() {
	  Reporter.log("Search Product",true);
  }
  @Test(groups ="Regression")
  public void enterProductName() {
	  Reporter.log("Enter Product",true);
 }
  @Test(groups ="Regression")
  public void blankSearch() {
	  Reporter.log("Blank Search",true);
  }
}