package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import Base.BasePage;

public class CheckoutPage extends BasePage {

	public CheckoutPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//input[@id='first-name']")
	public WebElement fName;

	@FindBy(xpath = "//input[@id='last-name']")
	public WebElement lName;

	@FindBy(xpath = "//input[@id='postal-code']")
	public WebElement zipCode;

	@FindBy(xpath = "//input[@id='continue']")
	public WebElement ctinue;

	@FindBy(xpath = "//button[@id='finish']")
	public WebElement fnish;

	public ConfirmationPage enterDetails(String firstName, String lastName, String zCode) {

		fName.sendKeys(firstName);
		lName.sendKeys(lastName);
		zipCode.sendKeys(zCode);

		ctinue.click();
		fnish.click();

		return new ConfirmationPage(driver);
	}

}
