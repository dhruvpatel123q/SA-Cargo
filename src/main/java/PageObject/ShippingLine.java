package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ShippingLine extends BasePage {

	public ShippingLine(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//span[@class='menu-name ng-star-inserted'][normalize-space()='Shipping Lines']")
	WebElement Ship_Line;

	@FindBy(xpath = "//button[normalize-space()='3']")
	WebElement LastPages;
	
	
	
	@FindBy(xpath = "//td[normalize-space()='XPO Logistics']")
	WebElement Xpo_logistics;
	
	@FindBy(xpath = "//tbody/tr[7]/td[7]/div[1]/button[1]/span[1]")
	WebElement View;

	@FindBy(xpath = "//a[normalize-space()='Users']")
	WebElement Users;

	@FindBy(xpath = "//body[1]/app-root[1]/app-secure[1]/div[1]/div[1]/div[2]/div[1]/app-shipping-lines[1]/app-shipping-line-details[1]/div[1]/div[3]/app-shipping-line-users[1]/div[1]/div[2]/app-custom-grid[1]/div[1]/p-table[1]/div[1]/div[1]/table[1]/tbody[1]/tr[4]/td[6]/div[1]/button[3]/span[1]")
	WebElement Impersonate;

	@FindBy(xpath = "//span[@class='ng-star-inserted'][normalize-space()='Incident']")
	WebElement incident;

	public void Shiping() throws InterruptedException {

		Thread.sleep(2000);
		Ship_Line.click();
	}

	public void View_Data() throws InterruptedException {
		Thread.sleep(2000);
		View.click();
	}

	public void User() throws InterruptedException {
		Thread.sleep(2000);
		Users.click();
	}

	public void Impersonates() throws InterruptedException {
		Thread.sleep(6000);
		Impersonate.click();
	}

	public void Incident() throws InterruptedException {
		Thread.sleep(2000);
		incident.click();

	}

	public void LastPage() {
		LastPages.click();
	}
	
	@FindBy(xpath = "//td[normalize-space()='XPO Logistics']")
	WebElement xpoLogistics;


	@FindBy(xpath = "//button[normalize-space()='2']")
	WebElement PageIndication;

	public void PageIndication() {
		PageIndication.click();
	}




	
	


}
