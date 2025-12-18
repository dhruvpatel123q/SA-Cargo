package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ChatModule  extends BasePage {

	public ChatModule(WebDriver driver) {
		super(driver);
	}
	
	
	@FindBy(xpath = "//span[normalize-space()='Surveys']")
	WebElement Survey;
	
	@FindBy(xpath = "//button[normalize-space()='4']")
	WebElement threeBtn;
	
	@FindBy(xpath = "//body[1]/app-root[1]/app-secure[1]/div[1]/div[1]/div[2]/div[1]/app-survey-management[1]/app-survey-list[1]/div[1]/div[2]/app-custom-grid[1]/div[1]/p-table[1]/div[1]/div[1]/table[1]/tbody[1]/tr[8]/td[8]/div[1]/button[1]")
	WebElement viewBtn;
	
	
	@FindBy(xpath = "//a[normalize-space()='Chat']")
	WebElement chatBtn;
	
	@FindBy(xpath = "//button[@class='custom-main-btn p-button p-component p-button-small p-button-outlined p-button-sm']")
	WebElement SendMessageBtn;
	
	
	@FindBy(xpath = "//input[@id='title']")
	WebElement title;
	
	@FindBy(xpath = "//div[@class='ql-editor ql-blank']")
	WebElement message;
	
	
	@FindBy(xpath = "//span[normalize-space()='Submit']")
	WebElement submitBtn;
	
	
	public void Survey() throws InterruptedException {
		Survey.click();
		Thread.sleep(2000);
		threeBtn.click();
		Thread.sleep(2000);
		
	}
	
	public void View() throws InterruptedException {
		viewBtn.click();
		Thread.sleep(2000);
		
	}
	
	public void Chat() throws InterruptedException {
		chatBtn.click();
		Thread.sleep(2000);
		
	}
	
	public void SendMessage() throws InterruptedException {
		SendMessageBtn.click();
		Thread.sleep(2000);
		title.sendKeys("Test Title");
		Thread.sleep(2000);
		message.sendKeys("This is test message");
		Thread.sleep(2000);
		submitBtn.click();
		Thread.sleep(2000);
		
	}
	
	
	// Surveyor Module
	
	@FindBy(xpath = "//span[normalize-space()='Surveyors']")
	WebElement Surveyor;
	
	@FindBy(xpath = "//tbody/tr[9]/td[10]/div[1]/div[2]/button[1]/span[1]")
	WebElement surveyorViewBtn;
	
	@FindBy(xpath = "//span[normalize-space()='Surveys']")
	WebElement surveyTab;
	
	@FindBy(xpath = "//button[normalize-space()='2']")
	WebElement twoBtn;
	
	@FindBy(xpath = "//tbody/tr[9]/td[8]/div[1]/button[1]/span[1]")
	WebElement surveyViewBtn;
	
	
	public void Surveyor() throws InterruptedException {
		Surveyor.click();
		Thread.sleep(2000);
		surveyorViewBtn.click();
		Thread.sleep(2000);
		surveyTab.click();
		Thread.sleep(2000);
		twoBtn.click();
		Thread.sleep(2000);
		surveyViewBtn.click();
		Thread.sleep(2000);
		
	}
	
	
	
	
	
		

}
