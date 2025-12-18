package PageObject;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class ImpersonateLogin extends BasePage {

	public ImpersonateLogin(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//span[normalize-space()='Create']")
	WebElement Create_Survey;

	@FindBy(xpath = "//input[@id='billOfLading']")
	WebElement BillOflanding;

	@FindBy(xpath = "//input[@id='caseManagementReference']")
	WebElement CaseManagemetRef;

	@FindBy(xpath = "//p-select[@id='claimant']//chevrondownicon[@class='p-component p-iconwrapper ng-star-inserted']//*[name()='svg']")
	WebElement Dropdown;

	@FindBy(xpath = "//li[@id='claimant_0']")
	WebElement incident;

	@FindBy(xpath = "//span[@aria-label='Select Survey Reason']")
	WebElement Survey_select;

	@FindBy(xpath = "//input[@name='dateOfSurvey']")
	WebElement Date;

	@FindBy(xpath = "//span[normalize-space()='Lost of Items']")
	WebElement LOT;

	@FindBy(xpath = "//span[normalize-space()='14']")
	WebElement SelectDate;

	@FindBy(xpath = "//div[@data-placeholder='Survey Instructions and full claim/incident details']")
	WebElement Survey_Instructor;

	@FindBy(xpath = "//div[@data-placeholder='Address, phone number, email address etc.']")
	WebElement Survey_Address;

	@FindBy(xpath = "//span[@aria-label='Select Country']")
	WebElement Country;

	@FindBy(xpath = "//input[@role='searchbox']")
	WebElement SearchBox_country;

	@FindBy(xpath = "//div[@class='country-text'][normalize-space()='India']")
	WebElement Selected_state;

	@FindBy(xpath = "/html/body/app-root/app-secure/div/div/div[2]/div/app-survey-management/app-survey-form/div/form/div[1]/div[2]/div/div[3]/div[5]/div/app-custom-cities-selection/p-select/span")
	WebElement City;

	@FindBy(xpath = "//li[@role='option' and @aria-label='Mumbai ']")
	WebElement selected_city;

	@FindBy(xpath = "//input[@id='majorIncidentRef']")
	WebElement MajorIncidentRef;

	@FindBy(xpath = "//input[@name='qualityCheck']")
	WebElement quality_check;

	@FindBy(xpath = "//span[@aria-label='Select container type']")
	WebElement SelectContainerType;

	@FindBy(xpath = "//span[@class='ng-star-inserted'][normalize-space()='Reefer']")
	WebElement SelectedContainerType;

	@FindBy(xpath = "//span[@aria-label='Select reefer service']")
	WebElement select_reefer_service;

	@FindBy(xpath = "//span[normalize-space()='Standard']")
	WebElement selectedReferServices;

	@FindBy(xpath = "//input[@id='containerNumber_0']")
	WebElement Container;

	@FindBy(xpath = "//span[@aria-label='Select commodity']")
	WebElement select_Comodiy;

	@FindBy(xpath = "//li[@id='commodityId_2']")
	WebElement Commodity_Selection;

	@FindBy(xpath = "//input[@name='couldNotFindMatch']")
	WebElement CantFindMatch;

	@FindBy(xpath = "//input[@id='cargoDescription']")
	WebElement CargoDesc;

	@FindBy(xpath = "//input[@placeholder='Price']")
	WebElement Prices;

	@FindBy(xpath = "//input[@id='quantity']")
	WebElement Quantity;
	// File upload

	public void create_survey() throws InterruptedException {

		Thread.sleep(2000);
		Create_Survey.click();

	}

	public void billoflanding(String Landing) throws InterruptedException {
		Thread.sleep(2000);
		BillOflanding.sendKeys(Landing);
	}

	public void casemanagemetref(String Ref) throws InterruptedException {
		Thread.sleep(2000);
		CaseManagemetRef.sendKeys(Ref);
	}

	public void Claimant() throws InterruptedException {
		Thread.sleep(2000);
		Dropdown.click();
	}

	public void Incidents() throws InterruptedException {
		Thread.sleep(2000);
		incident.click();
	}

	public void Survey() {
		Survey_select.click();
	}

	public void LotsOfDetials() {
		LOT.click();
	}

	public void Date() {
		Date.click();
	}

	public void selectDate() {
		SelectDate.click();
	}

	public void survey_instructor(String Survey) {
		Survey_Instructor.sendKeys(Survey);
	}

	public void survey_address(String address) throws InterruptedException {
		Actions actions = new Actions(driver);
		actions.sendKeys(Survey_Address, Keys.PAGE_DOWN).perform();
		Survey_Address.sendKeys(address);
		Thread.sleep(4000);

	}

	public void selectCountry() throws InterruptedException {
		Thread.sleep(2000);
		Country.click();
	}

	public void searchBox_country(String Keys) {
		SearchBox_country.sendKeys(Keys);
	}

	public void Selected_Country() {
		Selected_state.click();
	}

	public void city() throws InterruptedException {
		Thread.sleep(2000);
		City.click();
	}

	public void selected_city() {
		selected_city.click();
	}

	public void majorincidentref(String ref) {
		MajorIncidentRef.sendKeys(ref);
	}

	public void Quality_check() {
		quality_check.click();
	}

	public void selectcontainertype() throws InterruptedException {
		Thread.sleep(4000);
		SelectContainerType.click();
	}

	public void selectedcontainertype() throws InterruptedException {
		SelectedContainerType.click();
		Thread.sleep(2000);
	}

	public void Select_reefer_service() {
		select_reefer_service.click();
	}

	public void SelectedReferServices() {
		selectedReferServices.click();
	}

	public void Container(String cont) {
		Container.sendKeys(cont);
	}

	public void select_Comodiy() {
		select_Comodiy.click();
	}

	public void Commodity_Selection() {
		Commodity_Selection.click();
	}

	public void CantFindMatch() {
		CantFindMatch.click();
	}

	public void CargoDesc(String Desc) {
		CargoDesc.sendKeys(Desc);
	}

	public void Price(String price) throws InterruptedException {
		Actions actions = new Actions(driver);
		actions.sendKeys(price, Keys.PAGE_DOWN).perform();
		Prices.sendKeys(price);
		Thread.sleep(2000);
	}

	public void Quantity(String qty) {
		Quantity.sendKeys(qty);
	}

	// Journey information

	@FindBy(xpath = "/html/body/app-root/app-secure/div/div/div[2]/div/app-survey-management/app-survey-form/div/form/div[4]/div/div[2]/div/div/div[1]/div/app-custom-cities-selection/p-select")
	WebElement Origin;

	@FindBy(xpath = "//li[@role='option' and @aria-label='Ahmedabad']")
	WebElement SelectedOrigin;

	@FindBy(xpath = "/html/body/app-root/app-secure/div/div/div[2]/div/app-survey-management/app-survey-form/div/form/div[4]/div/div[2]/div/div/div[2]/div/app-custom-cities-selection/p-select")
	WebElement Destination;

	@FindBy(xpath = "//li[@role='option' and @aria-label='Johor']")
	WebElement Selected_Destination;

	@FindBy(xpath = "//input[@name='deliveryDate']")
	WebElement Select_date;

	@FindBy(xpath = "//span[normalize-space()='20']")
	WebElement selected_Date;

	@FindBy(xpath = "//input[@id='vesselName']")
	WebElement vesselName;

	@FindBy(xpath = "//input[@id='voyageNumber']")
	WebElement VoyageNumber;

	@FindBy(xpath = "//div[@class='row g-3']//div[1]//div[1]//app-custom-file-upload[1]//div[1]//div[1]//p-fileupload[1]//div[1]//p-button[1]//button[1]")
	WebElement Upload1;

	@FindBy(xpath = "//div[3]//div[1]//app-custom-file-upload[1]//div[1]//div[1]//p-fileupload[1]//div[1]//p-button[1]//button[1]")
	WebElement Upload3;

	@FindBy(xpath = "//span[normalize-space()='Create new survey']")
	WebElement CreateNewSurvey;

	public void Origins() throws InterruptedException {
		Thread.sleep(3000);
		Origin.click();
	}

	public void SelectedOrigin() {
		SelectedOrigin.click();
	}

	public void Destination() {
		Destination.click();
	}

	public void Selected_Destination() {
		Selected_Destination.click();
	}

	public void Select_date() {
		Select_date.click();
	}

	public void selected_Date() {
		selected_Date.click();
	}

	public void vesselName(String vessel) {
		vesselName.sendKeys(vessel);
	}

	public void VoyageNumber(String Num) {
		Actions actions = new Actions(driver);
		actions.sendKeys(VoyageNumber, Keys.PAGE_DOWN).perform();
		VoyageNumber.sendKeys(Num);
	}

	public void newSurvey() {
		CreateNewSurvey.click();
	}

	// File Upload Logic

	@FindBy(xpath = "(//button[contains(@class,'p-fileupload-choose-button')])[1]//input[@type='file']")
	private WebElement uploadInputDiv1;

	@FindBy(xpath = "(//button[contains(@class,'p-fileupload-choose-button')])[2]//input[@type='file']")
	private WebElement uploadInputDiv2;

	@FindBy(xpath = "(//button[contains(@class,'p-fileupload-choose-button')])[3]//input[@type='file']")
	private WebElement uploadInputDiv3;

	public void uploadFiles(WebElement uploadInput, String... filePaths) {
		String files = String.join("\n", filePaths);
		uploadInput.sendKeys(files);
	}

	public void uploadFilesToAllDivs() throws InterruptedException {
		uploadFiles(uploadInputDiv1, "C:\\Users\\IPS-64\\Downloads\\Application.pdf");
		Thread.sleep(5000);

		uploadFiles(uploadInputDiv2, "C:\\Users\\IPS-64\\Downloads\\Application (1).pdf",
				"C:\\Users\\IPS-64\\Downloads\\Application (1).pdf");
		Thread.sleep(5000);
		uploadFiles(uploadInputDiv3, "C:\\Users\\IPS-64\\Downloads\\Application (1).pdf",
				"C:\\Users\\IPS-64\\Downloads\\Application (1).pdf",
				"C:\\Users\\IPS-64\\Downloads\\Application (1).pdf");

		Thread.sleep(2000);

	}

	@FindBy(xpath = "//span[normalize-space()='Submit']")
	WebElement Submit;

	public void Submit() {
		Submit.click();
	}

	// Parties Information

	@FindBy(xpath = "//span[normalize-space()='+ Add Party']")
	WebElement Add_Party;
	
	@FindBy(xpath = "//span[@aria-label='Select Party Type']")
	WebElement PartyName ;

	public void Add_Party() {
		Add_Party.click();
	}
	
	public void PartyName() {
		PartyName.click();
	}
	
	@FindBy(xpath = "//span[normalize-space()='Welcome To The Testing Channel']")
	WebElement PartySelection;
	
	public void PartySelection() {
		PartySelection.click();
	}
	
	@FindBy(xpath = "//input[@id='companyName0']")
	WebElement CompanyName;
	
	public void CompanyName(String name) {
		CompanyName.sendKeys(name);
	}
	
	
	// Exit Personate
	
	@FindBy(xpath = "//i[@class='pi pi-chevron-down']")
	WebElement ClickOnID;
	
	@FindBy(xpath = "//span[text()='Exit Impersonation']")
	WebElement ExitImpersonate;
	
	public void ClickOnID() {
		ClickOnID.click();
	}
	
	public void ExitImpersonate() {
		ExitImpersonate.click();
	}
	
	// AI Cancel Button 
	
	@FindBy(xpath = "//button[@aria-label='Close']")
	WebElement Closebtn;

	public void Closebtn() {
		Closebtn.click();
	}
	
}
