package learn_testscripts;

//import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(basic.ListenerImplementation.class)
public class AddToCartModule extends BaseClass {
	 @Test(groups ="SmokeTesting")
	  public void addProduct() {
		  //Assert.fail();
		  Reporter.log("Add Product",true);
	  }
	  @Test(groups ="Regression")
	  public void removeProduct() {
		 // Assert.fail();
		  Reporter.log("Remove Product",true);
	 }
	  @Test(groups ="Regression")
	  public void moveToCart() {
		  //Assert.fail();
		  Reporter.log("Move To Cart",true);
	  }
	}

