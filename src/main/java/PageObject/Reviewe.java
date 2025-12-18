package PageObject;

import java.util.Random;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Reviewe  extends BasePage{ 
	
	
	public Reviewe(WebDriver driver) {
		super(driver);
	}

	
	@FindBy(xpath = "//span[normalize-space()='Reviewers']")
	WebElement Reviewers;
	
	public void Reviewers() {
		Reviewers.click();
	}
	
	
	@FindBy(xpath = "//span[normalize-space()='Invite reviewer']")
	WebElement Invite_reviewer;
	
	
	public void Invite_reviewer() {
		Invite_reviewer.click();
	}
	
	
	@FindBy(xpath = "//input[@id='reviewerName']")
	WebElement Reviewer_name1;

	public void Reviewer_name() {
	    String[] names = {"John", "Michael", "Sophia", "Emma", "David", "Liam", "Ava", "Olivia","Bhavya","Vandit","Riya","Karan","Ananya","Ishaan","Meera"};
	    Random randon = new Random();
	    String randomName = names[randon.nextInt(names.length)];
	    Reviewer_name1.sendKeys(randomName);
	}
	
	
	@FindBy(xpath = "//input[@id='email']")
	WebElement Email;

	public void enterRandomEmail(String Emails) {
		Email.sendKeys(Emails);
	}
	

	@FindBy(xpath = "//input[@id='contactNumber']")
	WebElement ContactNumber;

	public void enterRandomMobile() {
	Random rand = new Random();
    String mobile = "9" + (100000000 + rand.nextInt(900000000));
    ContactNumber.sendKeys(mobile);
}
	
	@FindBy(xpath = "//span[normalize-space()='Invite Reviewer']")
	WebElement Invite_button;
	
	public void Invite_button() {
		Invite_button.click();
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
