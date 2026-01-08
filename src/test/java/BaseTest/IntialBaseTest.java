package BaseTest;

import java.time.Duration;
import java.util.Collections;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import utils.ExcelReader;

public class IntialBaseTest {

	public WebDriver driver;

	public ExcelReader excel = new ExcelReader(
			"C:\\Users\\Rahul Kashyap\\eclipse-workspace\\POM_SwagLab\\src\\test\\resources\\excel\\TestUserData.xlsx");

	@BeforeMethod
	public void setUp() {

		ChromeOptions ops = new ChromeOptions();
		ops.addArguments("--disable-notifications");
		ops.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));

		driver = new ChromeDriver(ops);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.saucedemo.com/");
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

}
