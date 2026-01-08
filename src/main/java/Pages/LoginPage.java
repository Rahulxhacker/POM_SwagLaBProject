package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import Base.BasePage;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//input[@id='user-name']")
	public WebElement uName;

	@FindBy(xpath = "//input[@id='password']")
	public WebElement uPass;

	@FindBy(xpath = "//input[@id='login-button']")
	public WebElement loginbtn;

	public ProductPage doLogin(String userName, String passWord) {
		uName.sendKeys(userName);
		uPass.sendKeys(passWord);
		loginbtn.click();
		return new ProductPage(driver);
	}

}
