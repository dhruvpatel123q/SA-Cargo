package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Login extends BasePage {

	public Login(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//input[@id='email']")
	WebElement Email;

	@FindBy(xpath = "//input[@placeholder='Password']")
	WebElement Password;

	@FindBy(xpath = "//input[@id='rememberMe']")
	WebElement Remember;

	@FindBy(xpath = "//a[normalize-space()='Forgot Password?']")
	WebElement Forgot_Password;

	@FindBy(xpath = "//span[@class='p-button-label']")
	WebElement login;

	public void Email(String name) throws InterruptedException {

		Thread.sleep(2000);
		Email.sendKeys(name);
	}

	public void Password(String pwd) throws InterruptedException {
		Thread.sleep(2000);
		Password.sendKeys(pwd);
	}

	public void Remember_Me() throws InterruptedException {
		Thread.sleep(2000);
		Remember.click();
	}

	public void Log() throws InterruptedException {
		Thread.sleep(2000);
		login.click();
	}

}
