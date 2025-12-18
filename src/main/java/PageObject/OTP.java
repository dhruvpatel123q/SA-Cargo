package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OTP extends BasePage {

	public OTP(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//img[@alt='JA']")
	WebElement jaLogo;

	public void jaLogo() {
		 jaLogo.click();
	}
	
	@FindBy(xpath="//span[normalize-space()='Profile']")
	WebElement profile;
	
	public void Profile() {
		profile.click();
	}
	
	@FindBy(xpath="//input[@name='isActive']")
	WebElement status;
	
	public void Status() {
		 status.click();
	}
	
	
	@FindBy(xpath="//span[normalize-space()='Logout']")
	WebElement logout;
	
	public void Logout() {
		 logout.click();
	}
	
	
	@FindBy(xpath = "//i[@class='pi pi-chevron-down']")
	WebElement downArrow;
	
	
	public void DownArrow() {
		 downArrow.click();
	}
	
	
	@FindBy(xpath = "//span[normalize-space()='Update Profile']")
	WebElement updateProfile;
	
	public void UpdateProfile() {
		 updateProfile.click();
	}
	
}
