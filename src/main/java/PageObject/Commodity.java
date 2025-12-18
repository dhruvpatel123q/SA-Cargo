package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Commodity extends BasePage{

	public Commodity(WebDriver driver) {
		super(driver);
	} 
	
	@FindBy(xpath = "//span[normalize-space()='Commodity Cat.']")
	WebElement CommodityCat;
	
	public void CommodityCat() {
		CommodityCat.click();
	}
	
	@FindBy(xpath = "//span[normalize-space()='Add commodity cat.']")
	WebElement AddCommodityCat;
	
	public void AddCommodityCat() {
	AddCommodityCat.click();
	}
	
	@FindBy(id = "/html/body/app-root/app-secure/div/div/div[2]/div/app-commodity-category/app-commodity-category-form/p-dialog/div/div/div/div/div[2]/form/div[1]/input")
	WebElement CommodityName;
	
	public void CommodityName(String name) {
		CommodityName.sendKeys(name);
	}
	
	@FindBy(id = "//span[normalize-space()='Submit']")
	WebElement Submit;
	
		public void Submit() {
		Submit.click();
	}
		
	@FindBy(xpath = "//span[normalize-space()='Cancel']")
	WebElement Cancel;
	
	public void Cancel() {
		Cancel.click();
	}
	
	

}
