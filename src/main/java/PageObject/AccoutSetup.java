package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccoutSetup extends BasePage{

	public AccoutSetup(WebDriver driver) {
		super(driver);
	}
	
	
	@FindBy(xpath = "/html/body/app-root/app-invite-user/div/p-card/div/div/div/form/div[1]/p-password/div/input")
	WebElement NewPassword;
	
	public void NewPassword(String newpassword) {
		NewPassword.sendKeys(newpassword);
	}
	
	@FindBy(xpath = "/html/body/app-root/app-invite-user/div/p-card/div/div/div/form/div[2]/p-password/div/input")
	WebElement ConfirmPassword;
	
	public void ConfirmPassword(String confirmpassword) {
		ConfirmPassword.sendKeys(confirmpassword);
	}
	
	@FindBy(xpath = "//button[@type='submit']")
	WebElement SubmitButton;
	
	public void SubmitClick() {
		SubmitButton.click();
	}
	
	

}
