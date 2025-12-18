package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class YopmailPage extends BasePage{ 
	
	public YopmailPage(WebDriver driver) {
		super(driver);
	}
 
	@FindBy(xpath = "//input[@id='login']")
	WebElement emailField;
 
	@FindBy(xpath = "//i[@class='material-icons-outlined f36']")
	WebElement checkInboxButton;
 
	@FindBy(xpath = "//button[@id='refresh']")
	WebElement refreshButton;
 
	// Email list is usually in a frame with id "ifinbox"
	@FindBy(xpath = "//div[@class='m']/button[1]//div[normalize-space()=\"You’re Invited to Join the SA Cargo Platform\"]")
	WebElement invitationEmail;
 
	// Activation link is inside "ifmail" frame
	@FindBy(xpath = "//a[normalize-space()='click this link']")
	WebElement activationLink;
 
	// --- Methods ---
	public void enterEmail(String email) {
		emailField.clear();
		emailField.sendKeys(email);
	}
 
	public void clickCheckInbox() {
		checkInboxButton.click();
	}
 
	public void clickRefreshButton() {
		refreshButton.click();
	}
 
	public void openInvitationEmail() {
		driver.switchTo().frame("ifinbox");
		invitationEmail.click();
		driver.switchTo().defaultContent();
	}
 
	public void clickActivationLink() {
		driver.switchTo().frame("ifmail");
		activationLink.click();
		driver.switchTo().defaultContent();
	}
	
	
	// Method to click on reset link in the email
	
	@FindBy(xpath = "//*[@id=\"mail\"]/div/div/div/p[3]/a")
	WebElement resetLink;
	
	public void clickresetLink() {
		driver.switchTo().frame("ifmail");
		resetLink.click();
		driver.switchTo().defaultContent();
	}

}
