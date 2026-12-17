package testscripts;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class SearchModule extends BaseClass{
	@Test(groups = "SmokeTest")
public void searchForaProduct() {
	Reporter.log("searchForaProduct",true);
}
	@Test(groups = "Regression")
public void searchInvalidProduct() {
	Reporter.log("searchInvalidProduct",true);
}
	@Test(groups = "Regression")
public void enterEmptyValues() {
	Reporter.log("enterEmptyValues",true);
}
}
