package PageObject;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ShippingLineMailCode extends BasePage{

	public ShippingLineMailCode(WebDriver driver) {
		super(driver);
	}
	
	
 
	@FindBy(xpath = "//li//span[normalize-space()=\"Shipping Lines\"]")
	WebElement shippingLineMenu;
 
	@FindBy(xpath = "//tr[7]//td[7]//button//span[normalize-space()=\"visibility\"]")
	WebElement ShippingLineViewButton;
 
	@FindBy(xpath = "//a[normalize-space()='Users']")
	WebElement UsersMenu;
 
	@FindBy(xpath = "//button[@class='p-ripple p-button p-component p-button-primary p-button-sm']")
	WebElement AddUserButton;
 
	@FindBy(xpath = "//input[@placeholder='Name']")
	WebElement UserName;
 
	@FindBy(xpath = "//input[@placeholder='Email address']")
	WebElement UserEmail;
 
	@FindBy(xpath = "//span[@aria-label='Select Country']")
	WebElement SelectCountryDropdown;
 
	@FindBy(xpath = "//input[@role='searchbox']")
	WebElement CountrySearchBox;
 
	@FindBy(xpath = "//li[@aria-label='India']")
	WebElement SelectCountry;
 
	@FindBy(xpath = "//input[@placeholder='Phone number']")
	WebElement PhoneNumber;
 
	@FindBy(xpath = "//span[@aria-label='Select access level']")
	WebElement AccessLevelDropdown;
 
	@FindBy(xpath = "//li[@aria-label=\"Global\"]")
	WebElement SelectAccessLevel;
 
	@FindBy(xpath = "//span[@class='p-button-label ng-star-inserted']")
	WebElement InviteUserButton;
 
	@FindBy(xpath = "//button[@ptooltip='Resend Invitation']")
	WebElement ResendInvitationButton;
 
	@FindBy(xpath = "//span[normalize-space()='Yes']")
	WebElement yesButton;
 
	// Methods
 
	public void switchToYopmail() {
		String parentTab = driver.getWindowHandle();
 
		((JavascriptExecutor) driver).executeScript("window.open('https://yopmail.com','_blank');");
 
		
		Set<String> allTabs = driver.getWindowHandles();
		for (String tab : allTabs) {
			if (!tab.equals(parentTab)) {
				driver.switchTo().window(tab);
				System.out.println("Now in Yopmail tab: " + driver.getTitle());
				return;
			}
		}
	}
 
	public void clickOnShippingLineMenu() throws InterruptedException {
		Thread.sleep(2000);
		shippingLineMenu.click();
	}
 
	public void clickOnShippingLineViewButton() throws InterruptedException {
		Thread.sleep(2000);
		 ShippingLineViewButton.click();
	}
 
	public void clickOnUsersMenu() throws InterruptedException {
		Thread.sleep(2000);
		UsersMenu.click();
	}
 
	public void clickOnAddUserButton() throws InterruptedException {
		Thread.sleep(2000);
		AddUserButton.click();
	}
 
	public void enterUserName(String name) throws InterruptedException {
		Thread.sleep(2000);
		UserName.sendKeys(name);
	}
 
	public void enterUserEmail(String email) throws InterruptedException {
		Thread.sleep(2000);
		UserEmail.sendKeys(email);
	}
 
	public void selectCountry(String country) throws InterruptedException {
		Thread.sleep(2000);
		SelectCountryDropdown.click();
		Thread.sleep(2000);
		CountrySearchBox.sendKeys(country);
		Thread.sleep(2000);
		SelectCountry.click();
	}
 
	public void enterPhoneNumber(String phone) throws InterruptedException {
		Thread.sleep(2000);
		PhoneNumber.sendKeys(phone);
	}
 
	public void selectAccessLevel() throws InterruptedException {
		Thread.sleep(2000);
		AccessLevelDropdown.click();
		Thread.sleep(2000);
		SelectAccessLevel.click();
	}
 
	public void clickOnInviteUserButton() throws InterruptedException {
		Thread.sleep(2000);
		InviteUserButton.click();
	}
 
	public void clickOnResendInvitationButton() throws InterruptedException {
		Thread.sleep(2000);
		ResendInvitationButton.click();
		Thread.sleep(2000);
		yesButton.click();
	}
	
	
	@FindBy(xpath = "//p-toastitem//div[contains(@class,'p-toast-message')]")
	WebElement toasterMessage;

	// Method to get toaster text dynamically
	public String getToasterMessage() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    WebElement toast = wait.until(ExpectedConditions.visibilityOf(toasterMessage));
	    return toast.getText().trim();
	}
	
	public void switchToNewWindow() {
	    String parentWindow = driver.getWindowHandle();
	    Set<String> allWindows = driver.getWindowHandles();
	    for (String window : allWindows) {
	        if (!window.equals(parentWindow)) {
	            driver.switchTo().window(window);
	            break;
	        }
	    }

	}
	
}
