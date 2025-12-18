package PageObject;

import java.util.Random;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class inviteSurveyour extends BasePage{

	public inviteSurveyour(WebDriver driver) {
		super(driver);
	}

	
	@FindBy(xpath = "//span[normalize-space()='Surveyors']")
	WebElement Surveyors;
	
	@FindBy(xpath = "//span[normalize-space()='Invite surveyor']")
	WebElement Invite_surveyor;
	
	@FindBy(xpath = "//input[@id='surveyorName']")
	WebElement Surveyor_name;
	
	@FindBy(xpath = "//span[@aria-label='Select or search company']")
	WebElement Company_name;
	
	@FindBy(xpath ="//p-selectitem//li[@role='option']//span[normalize-space(text())='bata']")
	WebElement Select_company;
	
	@FindBy(xpath = "//input[@id='email']")
	WebElement Email;
	
	@FindBy(xpath = "//span[normalize-space()='Invite Surveyor']")
	WebElement Invite_Surveyor_button;
	
	@FindBy(xpath = "//div[@role='alert']")	
	WebElement Success_message;
	
	public void Surveyors() {
		Surveyors.click();
	}
	
	public void Invite_surveyor() {
		Invite_surveyor.click();
	}
	
	public void Surveyor_name(String name) {
		Surveyor_name.sendKeys(name);
	}
	
	public void Company_name() {
		Company_name.click();
	}
	
	public void selectCompany(String companyName) {
	    WebElement element = null;

	    switch (companyName) {
	        case "QA Companies":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='QA Companies']"));
	            break;

	        case "Shipping Line Companies":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='Shipping Line Companies']"));
	            break;

	        case "Shipping Line Company PVT LTD.":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='Shipping Line Company PVT LTD.']"));
	            break;

	        case "bata":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='bata']"));
	            break;

	        case "QAteam":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='QAteam']"));
	            break;

	        case "Boat":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='Boat']"));
	            break;

	        case "LG":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='LG']"));
	            break;

	        default:
	            throw new IllegalArgumentException("Invalid company name: " + companyName);
	    }

	    if (element != null) {
	        element.click();
	    }
	}

	

	
	public void Email(String email) {
		Email.sendKeys(email);
	}
	
	public void Invite_Surveyor_button() {
		Invite_Surveyor_button.click();
	}
	
	
	public String getRandomEmail() {
	    String chars = "abcdefghijklmnopqrstuvwxyz";
	    StringBuilder sb = new StringBuilder();
	    Random random = new Random();

	    for (int i = 0; i < 7; i++) {
	        sb.append(chars.charAt(random.nextInt(chars.length())));
	    }

	    return sb.toString();
	}
	
	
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
	
	
	@FindBy(xpath = "//span[@aria-label='Select Country']")
	WebElement CountryDropdown;
	
	public void CountryDropdown() {
		CountryDropdown.click();
	}
	
	@FindBy(xpath = "//li[@role='option' and normalize-space(@aria-label)='American Samoa']")
	WebElement SelectCountry;

	public void selectCountry(String countryName) {
	    WebElement element = null;

	    switch (countryName) {
	        case "India":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='India']"));
	            break;

	        case "United States":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='United States']"));
	            break;

	        case "Canada":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='Canada']"));
	            break;

	        case "Australia":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='Australia']"));
	            break;

	        case "United Kingdom":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='United Kingdom']"));
	            break;

	        case "Germany":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='Germany']"));
	            break;

	        case "France":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='France']"));
	            break;

	        default:
	            throw new IllegalArgumentException("Invalid country name: " + countryName);
	    }

	    if (element != null) {
	        element.click();
	    }
	}
	
	
	@FindBy(xpath = "//span[@aria-label='City name']")
	WebElement CityDropdown;
	
	public void CityDropdown() {
		CityDropdown.click();
	}
	
	@FindBy(xpath = "//li[@role='option' and normalize-space(@aria-label)='Ahmedabad']")
	WebElement SelectCity;
	
	public void selectCity(String cityName) {
	    WebElement element = null;

	    switch (cityName) {
	        case "Ahmedabad":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='Ahmedabad']"));
	            break;

	        case "Mumbai":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='Mumbai']"));
	            break;

	        case "New York":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='New York']"));
	            break;

	        case "Los Angeles":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='Los Angeles']"));
	            break;

	        case "Toronto":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='Toronto']"));
	            break;

	        case "Vancouver":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='Vancouver']"));
	            break;

	        case "Sydney":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='Sydney']"));
	            break;

	        default:
	            throw new IllegalArgumentException("Invalid city name: " + cityName);
	    }

	    if (element != null) {
	        element.click();
	    }
	}
	
	@FindBy(xpath = "//input[@placeholder='Phone Number']")
	WebElement PhoneNumber;
	
	public void PhoneNumber(String phone) {
		PhoneNumber.sendKeys(phone);
	}
	
	
	@FindBy(xpath = "//textarea[@placeholder='Address detail']")
	WebElement Address;
	
	public void Address(String address) {
		Address.sendKeys(address);
	}
	
	
	@FindBy(xpath = "//div[@class='p-multiselect-label p-placeholder' and normalize-space(text())='Select countries']")
	WebElement SelectCountries;
	
	public void SelectCountries() {
		SelectCountries.click();
	}
	
	@FindBy(xpath = "//input[@aria-label='Anguilla']")
	WebElement SelectCountry1;
	
	
	public void selectCountry1(String countryName) {
	    WebElement element = null;

	    switch (countryName) {
	        case "Anguilla":
	            element = driver.findElement(By.xpath("//input[@aria-label='Anguilla']"));
	            break;

	        case "United States":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='United States']"));
	            break;

	        case "Canada":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='Canada']"));
	            break;

	        case "Australia":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='Australia']"));
	            break;

	        case "United Kingdom":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='United Kingdom']"));
	            break;

	        case "Germany":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='Germany']"));
	            break;

	        case "France":
	            element = driver.findElement(By.xpath("//li[@role='option' and @aria-label='France']"));
	            break;

	        default:
	            throw new IllegalArgumentException("Invalid country name: " + countryName);
	    }

	    if (element != null) {
	        element.click();
	    }
	}
	
	
	@FindBy(xpath = "//button[@type='button']")
	WebElement Submit_button;
	
	public void Submit_button() {
		Submit_button.click();
	}
	
	
	
	
	
	
}
