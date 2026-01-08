package TestCases;

import java.util.Hashtable;

import org.testng.Assert;
import org.testng.annotations.Test;

import BaseTest.IntialBaseTest;
import Pages.CartPage;
import Pages.CheckoutPage;
import Pages.ConfirmationPage;
import Pages.LoginPage;
import Pages.ProductPage;
import utils.DataProviderUtil;

public class Logintest extends IntialBaseTest {

	@Test(dataProviderClass = DataProviderUtil.class, dataProvider = "dp")
	public void loginData(Hashtable<String, String> data) {
		LoginPage login = new LoginPage(driver);
		login.doLogin(data.get("userName"), data.get("passWord"));

		ProductPage prodPage = new ProductPage(driver);
		prodPage.addToCartTest();
		prodPage.goToCartTest();

		CartPage cart = new CartPage(driver);
		cart.clkCheckOut();

		CheckoutPage checkout = new CheckoutPage(driver);
		checkout.enterDetails(data.get("FirstName"), data.get("LastName"), data.get("ZipCode"));

		ConfirmationPage confirm = new ConfirmationPage(driver);
		Assert.assertEquals(confirm.getSuccessMessage(), "Thank you for your order!");

	}

}
