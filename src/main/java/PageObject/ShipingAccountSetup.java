package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ShipingAccountSetup extends BasePage{
	
	public ShipingAccountSetup(WebDriver driver) {
		super(driver);
	}


	
	
	
	@FindBy(xpath = "//input[@placeholder='New Password']")
	WebElement NewPassword;
	
	public void NewPassword(String newpassword) {
		NewPassword.sendKeys(newpassword);
	}
	
	
	@FindBy(xpath = "//input[@placeholder='Confirm Password']")
	WebElement ConfirmPassword;
	
	public void ConfirmPassword(String confirmpassword) {
		ConfirmPassword.sendKeys(confirmpassword);
	}
	
	@FindBy(xpath = "//button[@type='submit']")
	WebElement Submit;
	 
	public void Submit() {
		Submit.click();
	}	 
	 
	 
}
	 