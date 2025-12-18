package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class Surveyour_PAssword_Forgot extends BasePage 
{

	public Surveyour_PAssword_Forgot(WebDriver driver) {
		super(driver);
	}
	
	
	@FindBy(xpath="//a[normalize-space()='Forgot Password?']") 
	WebElement profile;
	
	@FindBy(xpath="//input[@id='email']")
	WebElement email;
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement submit;
	
	
	public void Profile() {
		profile.click();
	}
	
	public void Email(String email1) {
		email.sendKeys(email1);
	}
	
	public void Submit() {
		submit.click();
	}
	
	
	@FindBy(xpath="//input[@placeholder='New Password']")
	WebElement newpassword;
	
	@FindBy(xpath="//input[@placeholder='Confirm Password']")
	WebElement confirmpassword;
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement reset;
	
	public void NewPassword(String newpass) {
		newpassword.sendKeys(newpass);
	}
	
	public void ConfirmPassword(String confirmpass) {
		confirmpassword.sendKeys(confirmpass);
	}
	
	public void Reset() {
		reset.click();
	}
	

	@FindBy(xpath="//iframe[@id='ifmail']")
	WebElement successIframe;

	@FindBy(xpath="//span[contains(text(),'Your account is now secured with the new password')]")
	WebElement message;

	public String getSuccessMessage() {
	    // Switch into iframe
	    driver.switchTo().frame(successIframe);

	    String msg = message.getText().trim();

	    // Switch back to main page
	    driver.switchTo().defaultContent();

	    return msg;
	}

	
	
	

}
