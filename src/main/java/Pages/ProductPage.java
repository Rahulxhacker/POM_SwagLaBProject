package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import Base.BasePage;

public class ProductPage extends BasePage {

	public ProductPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//button[@id='add-to-cart-sauce-labs-backpack']")
	public WebElement addToCart;

	@FindBy(xpath = "//a[@class='shopping_cart_link']")
	public WebElement goToCart;

	public void addToCartTest() {
		addToCart.click();
	}

	public CartPage goToCartTest() {
		goToCart.click();
		return new CartPage(driver);
	}

}
