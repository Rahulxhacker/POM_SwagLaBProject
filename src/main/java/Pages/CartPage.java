package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import Base.BasePage;

public class CartPage extends BasePage {
	
	public CartPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}


	@FindBy(xpath = "//button[@id='checkout']")
	public WebElement checkOut;
	
	
	public void clkCheckOut() {
		checkOut.click();
	}
	
	
}
