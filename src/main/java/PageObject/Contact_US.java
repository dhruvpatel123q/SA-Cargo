package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Contact_US extends BasePage {
	

	public Contact_US(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//i[@class='pi pi-question-circle']")
	WebElement Contact_us;
	
	public void Contact_us() {
		Contact_us.click();
	}
	
	@FindBy(xpath = "//span[normalize-space()='Contact support']")
	WebElement Contact_us_text;
	
	public void Contacttext() {
		 Contact_us_text.click();
	}
	
	@FindBy(xpath = "//input[@id='fullname']")
	WebElement Message;
	
	public void Message(String message) {
		Message.sendKeys(message);
	}
	
	@FindBy(xpath = "//input[@id='email']")
	WebElement Email;
	
	public void Email(String email) {
		Email.sendKeys(email);
	}
	
	@FindBy(xpath = "//span[@aria-label='Select Country']")
	WebElement Country;
	
	public void Country() {
		Country.click();
	}
	
	@FindBy(xpath = "//input[@role='searchbox']")
	WebElement selectCountry;
	
	public void selectCountry(String country) {
		selectCountry.sendKeys(country);
		driver.findElement(By.xpath("//li[@aria-label='" + country + "']")).click();
	}
	
	@FindBy(xpath = "//textarea[@id='message']")
	WebElement Message_box;
	
	public void Message_box(String messagebox) {
		Message_box.sendKeys(messagebox);
	}
	
    @FindBy(xpath = "//input[@type='file']")
    WebElement uploadInput;

    public void uploadFile(String filePath) {
        uploadInput.sendKeys(filePath);
    }
    
    @FindBy(xpath = "//span[normalize-space()='Submit']")
    WebElement Submit;
    
    public void Submit() {
		Submit.click();
	}
	
	
	
}
