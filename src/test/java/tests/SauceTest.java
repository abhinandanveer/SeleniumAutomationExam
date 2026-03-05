package tests;

import org .testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.LoginPage;
import pages.ProductPage;

public class SauceTest extends BaseTest {
	
	@Test
	public void loginTest() {
		LoginPage login= new LoginPage(driver);
		login.login("standard_user","secret_sauce");
		Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
		
	}
	@Test
	public void addToCartTest() {
		LoginPage login = new LoginPage(driver);
		login.login("standard_user","secret_sauce");
		
		ProductPage product = new ProductPage(driver);
		
		product.addProduct();
		product.openCart();
		
		Assert.assertTrue(driver.getCurrentUrl().contains("cart"));

		
	}
	@Test
	public void checkoutTest() {
		LoginPage login = new LoginPage(driver);
		login.login("standard_user","secret_sauce");
		
		ProductPage product =new ProductPage(driver);
		
		product.addProduct();
		product.openCart();
		product.checkout();
		product.enterDetails();
		product.continueCheckout();
		product.finish();
		
		Assert.assertTrue(driver.getPageSource().contains("Thank you for your order"));
	}

		
	

}
