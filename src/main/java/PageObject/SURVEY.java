package PageObject;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
/**
 * 
 */
public class SURVEY extends BasePage {

	public SURVEY(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//input[@type='checkbox' and contains(@class,'p-checkbox-input')]")
	WebElement checkBox;

	@FindBy(xpath = "//span[text()='Send To Surveyor']/parent::button")
	WebElement sendToSurveyorButton;

	@FindBy(xpath = "//span[normalize-space()='Surveys']")
	WebElement Survey;

	@FindBy(xpath = "//button[normalize-space()='5']")
	WebElement secondPage1;
	
	public void secondPage1() {
		secondPage1.click();
	}
	
	@FindBy(xpath = "//button[normalize-space()='7']")
	WebElement secondPage;

	@FindBy(xpath = "//tbody/tr[2]/td[10]/div[1]/div[2]/button[1]/span[1]")
	WebElement Surveyor_Impersonate;

	@FindBy(xpath = "//span[normalize-space()='Surveyors']")
	WebElement Surveyors;

	@FindBy(xpath = "//span[normalize-space()='Surveys']")
	WebElement Surveyy;

//	@FindBy(xpath = "//button[normalize-space()='2']")
//	WebElement ViewDetail;

	@FindBy(xpath = "//tbody/tr[1]/td[8]/div[1]/button[1]/span[1]")
	WebElement View;

	@FindBy(xpath = "//button[contains(@class,'custom-action-icon-btn') and @ptooltip='View Details']")
	WebElement SurveyReport;

	@FindBy(xpath = "//a[normalize-space()='Survey Report']")
	WebElement Start_Survey;

	@FindBy(xpath = "//button[normalize-space()='2']")
	WebElement SecondSurveyAfterImpersonate;

	@FindBy(xpath = "//span[normalize-space()='Start Survey']")
	WebElement SELECTbTN;

	// Surveyor reference

	@FindBy(xpath = "//input[@placeholder='Surveyor reference']")
	WebElement Surveyor_Reference;
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[2]/app-survey-fill-tab-bottom-panel/div[2]/div/app-attachments-tab/p-fileupload/div/div[2]/div")
	WebElement Attachments;

	@FindBy(xpath = "//span[normalize-space()='Next']")
	WebElement Nextbtn;

	// Target the hidden input, not the div
	@FindBy(xpath = "(//div[@class='upload-placeholder ng-star-inserted'])[1]")
	WebElement fileUploadInput;


	@FindBy(xpath = "//input[@name='surveyCancelled']")
	WebElement SurveyCancel;

	@FindBy(xpath = "//input[@placeholder='dd-mm-yyyy']")
	WebElement Date;

	@FindBy(xpath = "//input[@id='address']")
	WebElement email_adderss;

	@FindBy(xpath = "//div[@aria-label='dropdown trigger']")
	WebElement Dropdown;

	@FindBy(xpath = "//span[normalize-space()='Terminal']")
	WebElement Terminal;

	@FindBy(xpath = "//p-button[@label='Next']//button[@type='button']")
	WebElement NextBtn1;

	@FindBy(xpath = "//input[@name='otherParties']")
	WebElement Addparty;

	@FindBy(xpath = "//input[@id='name']")
	WebElement PartyName;

	@FindBy(xpath = "//input[@id='company']")
	WebElement PartyCompany;

	@FindBy(xpath = "//input[@id='onBehalfOf']")
	WebElement OnBehalf_Of;

	@FindBy(xpath = "//input[@id='email']")
	WebElement PartyEmail;

	@FindBy(xpath = "//input[@id='phone']")
	WebElement PhoneNum;

	@FindBy(xpath = "//span[normalize-space()='Next']")
	WebElement NEXTBUTTON;

	@FindBy(xpath = "//*[@id=\"hasSurveyPerformed\"]/span")
	WebElement SurveyPerformed;

	@FindBy(xpath = "//li[@id='hasSurveyPerformed_1']")
	WebElement Yes;

	@FindBy(xpath = "//li[@id='hasSurveyPerformed_2']")
	WebElement No;

	@FindBy(xpath = "//*[@id=\"officierPresent\"]/span")
	WebElement SurveyGovernment;

	@FindBy(xpath = "//li[@id='officierPresent_1']")
	WebElement Gov1_yes;

	@FindBy(xpath = "//li[@id='officierPresent_2']")
	WebElement Gov2_yes;

	@FindBy(xpath = "//input[@id='explainReason']")
	WebElement Reason;

	@FindBy(xpath = "//span[@aria-label='Please select an option']")
	WebElement Certificate_Issue;

	@FindBy(xpath = "//li[@id='certificateIssued_1']")
	WebElement CertificateYes;

	@FindBy(xpath = "//li[@id='certificateIssued_2']")
	WebElement CertificateNo;

	@FindBy(xpath = "//span[normalize-space()='Next']")
	WebElement next;

	
	public void Checkbox() {
		checkBox.click();
	}

	public void SendSurvey() {
		sendToSurveyorButton.click();
	}

	public void Survey() throws InterruptedException {
		Thread.sleep(6000);
		Survey.click();
	}

	public void secondPage() {
		secondPage.click();
	}

	public void Surveyor_Impersonate() {
		Surveyor_Impersonate.click();
	}

	public void Surveyors() {
		Surveyors.click();
	}

	public void Surveyy() {
		Surveyy.click();
	}

//	public void PageChange() {
//		ViewDetail.click();
//	}

	public void View() {
		View.click();
	}

	public void SurveyReport() {
		SurveyReport.click();
	}

	public void Start_Survey() {
		Start_Survey.click();
	}

	public void SecondSurveyAfterImpersonate() {
		SecondSurveyAfterImpersonate.click();
	}

	public void SELECTbTN() {
		SELECTbTN.click();
	}

	public void Surveyor_Reference(String Ref) {
		Surveyor_Reference.sendKeys(Ref);
	}


	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[2]/app-survey-fill-tab-bottom-panel/div[2]/div/app-attachments-tab/p-fileupload/div/div[2]/div")
	WebElement uploadButton;

	public void uploadFilesToAttachments(String filePath) throws AWTException {
	    uploadButton.click(); 

	    StringSelection selection = new StringSelection(filePath);
	    Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

	    Robot robot = new Robot();
	    robot.delay(1000);

	    // Press CTRL+V
	    robot.keyPress(KeyEvent.VK_CONTROL);
	    robot.keyPress(KeyEvent.VK_V);
	    robot.keyRelease(KeyEvent.VK_V);
	    robot.keyRelease(KeyEvent.VK_CONTROL);

	    // Press Enter
	    robot.keyPress(KeyEvent.VK_ENTER);
	    robot.keyRelease(KeyEvent.VK_ENTER);
	}



	public void Nextbtn() {
		Nextbtn.click();
	}

	public void SurveyCancel() {
		SurveyCancel.click();
	}

	public void Date() {
		Date.click();
	}

	public void email_adderss(String Email) {
		email_adderss.sendKeys(Email);
	}

	public void Dropdown() {
		Dropdown.click();
	}

	public void Terminal() {
		Terminal.click();
	}

	public void NextBtn1() {
		NextBtn1.click();
	}

	public void Addparty() {
		Addparty.click();
	}

	public void PartyName(String name) {
		PartyName.sendKeys(name);
	}

	public void PartyCompany(String Company) {
		PartyCompany.sendKeys(Company);
	}

	public void OnBehalf_Of(String Behalf) {
		OnBehalf_Of.sendKeys(Behalf);
	}

	public void PartyEmail(String Email) {
		PartyEmail.sendKeys(Email);
	}

	public void PartyPhoneNum(String Num) {
		PhoneNum.sendKeys(Num);
	}

	public void NEXTBUTTON() {
		NEXTBUTTON.click();
	}

	public void SurveyPerformed() {
		SurveyPerformed.click();
	}

	public void selectSurveyOption(String option) {
		if (option.equalsIgnoreCase("Yes")) {
			Yes.click();
		} else if (option.equalsIgnoreCase("No")) {
			No.click();
		}
	}

	public void SurveyGovernment() {
		SurveyGovernment.click();
	}

	public void selectGovOfficer(String option) {
		if (option.equalsIgnoreCase("Gov1")) {
			Gov1_yes.click();
		} else if (option.equalsIgnoreCase("Gov2")) {
			Gov2_yes.click();
		}
	}

	public void Certificate_Issue() throws InterruptedException {
		Thread.sleep(4000);
		Certificate_Issue.click();
	}

	public void selectCertificateOption(String option) {
		if (option.equalsIgnoreCase("Yes")) {
			CertificateYes.click();
		} else if (option.equalsIgnoreCase("No")) {
			CertificateNo.click();
		}
	}

	public void next() {
		next.click();
	}

	public void Reason(String Reasons) {
		Reason.sendKeys(Reasons);
	}

	
	// Container type & size
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-container-type-size-tab-content/div/div[1]/p-select/span")
	WebElement ContainerTypeMatch;
	
	public void ContainerTypeMatch() {
		ContainerTypeMatch.click();
	}
	
	@FindBy(xpath = "//li[@id='containerTypeMatch_1']")
	WebElement yes;
	
	public void yes() {
		yes.click();
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-container-type-size-tab-content/div/div[3]/p-select/span")
	WebElement containersizematch;
	
	public void containersizematch() {
		containersizematch.click();
	}
	
	@FindBy(xpath = "//li[@id='containerSizeMatch_2']")
	WebElement No1;
	
	public void No1() {
		No1.click();
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-container-type-size-tab-content/div/div[5]/p-select/span")
	WebElement correctcontainersize ;
	
	public void correctcontainersize() {
		correctcontainersize.click();
	}
	
	@FindBy(xpath = "//li[@id='correctContainerSize_2']")
	WebElement FourtyFiveSize ;
	
	public void FourtyFiveSize() {
		FourtyFiveSize.click();
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-container-type-size-tab-content/div/div[6]/p-select")
	WebElement  stuffingneeded ;  
	
	public void stuffingneeded() {
		stuffingneeded.click();
	}
	
	
	
	@FindBy(xpath = "//li[@id='correctContainerSize_1']")
	WebElement Yes1;
	
	public void Yes1() {
		Yes1.click();
	}
	
	@FindBy(xpath = "//input[@id='sealDiscrepancy']")
	WebElement containernumber ;


	public void containernumber(String num) {
		containernumber.sendKeys(num);
	}
	
	@FindBy(xpath = "//p-button[@label='Next']//button[@type='button']")
	WebElement NextttBtn;

	public void NextttBtn() {
		NextttBtn.click();
	}
	
	
	
	public void uploadMultipleFiles(String... filePaths) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    
	    // Wait for the hidden input (change the XPath to match your HTML)
	    WebElement fileUploadInput = wait.until(ExpectedConditions.presenceOfElementLocated(
	        By.xpath("//input[@aria-label='Browse Files']")
	    ));

	    // Combine multiple files if needed
	    String files = String.join("\n", filePaths);

	    // Send files
	    fileUploadInput.sendKeys(files);
	}

	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-seals-tab-content/div/div[1]/p-select")
	WebElement seals ;

	public void seals() {
		seals.click();
	}
	
	
	@FindBy(xpath ="//span[normalize-space()='No']")
	WebElement Seals_no;
	
	public void Seals_no() {
		Seals_no.click();
	}
	
	@FindBy(xpath = "//p-select[@id='seenKept']//span[@aria-label='Please select an option'][normalize-space()='Please select an option']")
	WebElement StuffingNeeded;
	
	public void StuffingNeeded() {
		StuffingNeeded.click();
	}
	
	
	@FindBy(xpath = "//span[normalize-space()='Yes']")
	WebElement StuffingYes;
	
	
	public void StuffingYes() {
		StuffingYes.click();
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-seals-tab-content/div/div[3]/p-select/span")
	WebElement Stufneed;
	
	public void Stufneed() {
		Stufneed.click();
	
	}
	
	@FindBy(xpath = "//li[@id='seenKept_1']")
	WebElement SeenKept1;
	
	public void SeenKept1() {
		SeenKept1.click();
	}
	
	
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-seals-tab-content/div/div[4]/p-select/span")
	WebElement SealNum;
	
	public void SealNum() {
		SealNum.click();
	}
	
	@FindBy(xpath = "//li[@id='sealNumberMatchBL_1']")
	WebElement SealNum1;
	
	public void SealNum1() {
		SealNum1.click();
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-seals-tab-content/div/div[5]/p-select/span")
	WebElement Performed;
	
		public void Performed() {
		Performed.click();
	}
	
	@FindBy(xpath = "//li[@id='correctContainerSize_2']")
	WebElement ContainerSize2;
	
	public void  ContainerSize2() {
		ContainerSize2.click();
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-cargo-description-tab-content/div/div[1]/p-select/span")
	WebElement ActualCargo;
	
	public void ActualCargo() {
		ActualCargo.click();
	}
	
	@FindBy(xpath = "//li[@id='hasSurveyPerformed_1']")
	WebElement HasPerformedSurvey;
	
	public void HasPerformedSurvey() {
		HasPerformedSurvey.click();
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-cargo-description-tab-content/div/div[3]/p-select/span")
	WebElement BLdesc;
	
	public void BLdesc() {
		BLdesc.click();
	}
	
	@FindBy(xpath = "//li[@id='hasSurveyPerformed_1']")
	WebElement HasSurveyPerformed1;
	
	public void HasSurveyPerformed1() {
		HasSurveyPerformed1.click();
	}
	
	@FindBy(xpath = "//input[@name='gateInDate']")
	WebElement GateInDate;
	
	public void GateInDate() {
		GateInDate.click();
	}
	
	@FindBy(xpath = "//span[normalize-space()='14']")
	WebElement ClickonDate ; 
	
	public void ClickonDate() {
		ClickonDate.click();
	}
	
	@FindBy(xpath = "//input[@name='loadingDate']")
	WebElement LoadingDate;
	
	public void LoadingDate() {
		LoadingDate.click();
	}
	
	@FindBy(xpath = "//span[normalize-space()='22']")
	WebElement ClickonDate1;
	
	public void ClickonDate1() {
		ClickonDate1.click();
	}
	
	@FindBy(xpath = "//input[@name='bookedETA']")
	WebElement BookedETA;
	
	public void BookedETA() {
		BookedETA.click();
	}
	
	@FindBy(xpath = "//span[normalize-space()='23']")
	WebElement ClickonDate2;
	
	public void ClickonDate2() {
		ClickonDate1.click();
	}
	
	@FindBy(xpath = "//input[@name='dischargeDate']")
	WebElement Dischargedate;
	
	public void Dischargedate() {
		Dischargedate.click();
	}
	
	@FindBy(xpath = "//span[normalize-space()='27']")
	WebElement ClickonDate3;
	
	public void ClickonDate3() {
		ClickonDate1.click();
	}
	
		@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-container-condition-tab-content/div/div/p-select/span")
	WebElement SiteSurvey;
	
	public void SiteSurvey() {
		SiteSurvey.click();
	}
	
	@FindBy(xpath = "//li[@id='containerOnSite_2']")
	WebElement ContaineronSite1;
	
	public void ContaineronSite1() {
		ContaineronSite1.click();
	}
	
	/*	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-container-condition-tab-content/div/div[3]/p-select/span")
	WebElement partially_loaded;
	
	public void partially_loaded() {
		partially_loaded.click();
	}
	
	@FindBy(xpath = "//li[@id='containerLoaded_1']")
	WebElement containerLoaded_1;

	public void containerLoaded_1() {
		containerLoaded_1.click();
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-container-condition-tab-content/div/div[4]/p-select/span")
	WebElement condition_of_the_container;
	
	public void condition_of_the_container() {
		condition_of_the_container.click();
	}
	
	@FindBy(xpath = "//span[normalize-space()='Sound']")
	WebElement Sound;
	
	public void Sound() {
		Sound.click();
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-container-condition-tab-content/div/div[5]/p-select/span")
	WebElement IMDGCode;
	
	public void IMDGCode() {
		IMDGCode.click();
	} */
	
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-reefer-settings-verification/div/div[1]/p-select/span")
	WebElement  actualtemperature;

	public void actualtemperature() {
		actualtemperature.click();
	}
	
	@FindBy(xpath = "//li[@id='reeferSettingAnswer_1']")
	WebElement reefersetting1;
	
	public void reefersetting1() {
		reefersetting1.click();
	}
	
	@FindBy(xpath = "//input[@id='reeferJustification']")
	WebElement Referjustfication;
	
	public void Referjustfication(String Key) {
		Referjustfication.sendKeys(Key);
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-reefer-settings-verification/div/div[3]/p-select/span")
	WebElement HumidityControl;
	
	public void HumidityControl() {
		HumidityControl.click();
	}
	
	@FindBy(xpath = "//li[@id='humidityControlActivated_1']")
	WebElement HumidityControl1;
	
	public void HumidityControl1() {
		HumidityControl1.click();
	}
	
	@FindBy(xpath = "//input[@id='humidityControlActivatedjustification']")
	WebElement HumidityJust1;
	
	public void HumidityJust1(String Key) {
		HumidityJust1.sendKeys(Key);
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-reefer-settings-verification/div/div[5]/p-select/span")
	WebElement CA;
	
	public void CA() {
		CA.click();
	}
	
	@FindBy(xpath = "//li[@id='consignmentConditions_1']")
	WebElement CA1;
	
	public void CA1() {
		CA1.click();
	}
	
	@FindBy(xpath = "//input[@id='consignmentConditionsjustification']")
	WebElement consignmentConditionsjustification;
	
	public void consignmentConditionsjustification(String Keys) {
		consignmentConditionsjustification.sendKeys(Keys);
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-reefer-settings-verification/div/div[8]/p-select/span")
	WebElement CT;
	
	public void CT() {
		CT.click();
	} 
	
	@FindBy(xpath = "//li[@id='consignmentCTprotocol_1']")
	 WebElement Protocol;

	public void Protocol() {
		Protocol.click();
	}

	@FindBy(xpath = "//input[@id='consignmentCTProtocoljustification']")
	WebElement ProtocolJustfication;
	
	public void ProtocolJustfication(String Keys) {
		ProtocolJustfication.sendKeys(Keys);
	}
	
	@FindBy(xpath = "//input[@value='false']")
	WebElement False;
	
	public void False() {
		False.click();
	}
	
	@FindBy(xpath = "//input[@id='sealDiscrepancy']")
	WebElement Further_Info;
	
	
	public void Further_Info(String key) {
		Further_Info.sendKeys(key);
	}
	
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-cargo-condition-tab-content/div/div/app-survey-custom-editor/div/p-editor/div/div[2]/div[1]")
	WebElement Desc1;
	
	public void Desc1(String key) {
		Desc1.sendKeys(key);
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-vertical-load-lines-tab-content/div/div/p-select/span")
	WebElement LineRespected;
	
	public void LineRespected() {
		LineRespected.click();
	}
	
	@FindBy(xpath = "//li[@id='verticalloadlines_1']")
	WebElement Verticallines1;

	public void Verticallines1() {
		Verticallines1.click();
	}

	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-horizontal-load-lines-tab-content/div/div[1]/p-select/span")
	WebElement HorizontalLines;
	
	public void HorizontalLines() {
		HorizontalLines.click();
	}
	
	@FindBy(xpath = "//span[@class='ng-star-inserted'][contains(text(),'NA / The Reefer container was available, but the c')]")
	WebElement HorizontalLines1;
	
	public void HorizontalLines1() {
		HorizontalLines1.click();
	}
	
	@FindBy(xpath = "//div[@class='col-md-12 mb-3']//app-survey-custom-editor//div//div[@class='ql-editor ql-blank']")
	WebElement Comments;
	
	public void Comments(String key) {
		Comments.sendKeys(key);
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-horizontal-load-lines-tab-content/div/div[3]/p-select/span")
	WebElement BulkCargo;
	
	public void BulkCargo() {
		BulkCargo.click();
	}

	@FindBy(xpath = "//li[@id='bafflePlate_1']")
	WebElement BulkCargo1;
	
	public void BulkCargo1() {
		BulkCargo1.click();
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-measure-temperature-tab-content/div/div[1]/p-select/span")
	WebElement MeasuredTemperature;
	
	public void MeasuredTemperature() {
		MeasuredTemperature.click();
	}
	
	@FindBy(xpath = "//li[@id='measureTemp_1']")
	WebElement MeasuredTemperature1;
	
	public void MeasuredTemperature1() {
		MeasuredTemperature1.click();
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-measure-temperature-tab-content/div/div[2]/p-select/span")
	WebElement TemperatureLocation;
	
	public void TemperatureLocation() {
		TemperatureLocation.click();
	}
	
	@FindBy(xpath = "//li[@id='cargofrozen_2']")
	WebElement Frozen;
	
	
	public void TemperatureLocation1() {
		Frozen.click();
	}
	
	@FindBy(xpath = "//input[@id='temperature']")
	WebElement Temperature;
	
	public void Temperature(String key) {
		Temperature.sendKeys(key);
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-measure-pulp-temperature-tab-content/div/p-table/div/div/table/tbody/tr[1]/td[2]/div/input")
	WebElement FrontTemp;
	
	public void FrontTemp(String key) {
		FrontTemp.sendKeys(key);
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-measure-pulp-temperature-tab-content/div/p-table/div/div/table/tbody/tr[1]/td[3]/div/input")
	WebElement MiddleTemp;

	public void MiddleTemp(String key) {
		MiddleTemp.sendKeys(key);
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-measure-pulp-temperature-tab-content/div/p-table/div/div/table/tbody/tr[1]/td[4]/div/input")
	WebElement RearTemp;
	
	public void RearTemp(String key) {
		RearTemp.sendKeys(key);
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-measure-pulp-temperature-tab-content/div/p-table/div/div/table/tbody/tr[2]/td[2]/div/input")
	WebElement MiddleTemp1;
	
	public void MiddleTemp1(String key) {
		MiddleTemp1.sendKeys(key);
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-measure-pulp-temperature-tab-content/div/p-table/div/div/table/tbody/tr[2]/td[3]/div/input")
		WebElement MiddleMiddle2;
	
	public void MiddleMiddle2(String key) {
		MiddleMiddle2.sendKeys(key);
	}

	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-measure-pulp-temperature-tab-content/div/p-table/div/div/table/tbody/tr[2]/td[4]/div/input")
		WebElement MiddleRear;

	public void MiddleRear(String key) {
		MiddleRear.sendKeys(key);
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-measure-pulp-temperature-tab-content/div/p-table/div/div/table/tbody/tr[3]/td[2]/div/input")
	WebElement BottomFront;
	
	public void BottomFront(String key) {
		BottomFront.sendKeys(key);
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-measure-pulp-temperature-tab-content/div/p-table/div/div/table/tbody/tr[3]/td[3]/div/input")
	WebElement BottomMiddle;
	
	public void BottomMiddle(String key) {
		BottomMiddle.sendKeys(key);
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-measure-pulp-temperature-tab-content/div/p-table/div/div/table/tbody/tr[3]/td[4]/div/input")
	WebElement BottomRear;
	
	public void BottomRear(String key) {
		BottomRear.sendKeys(key);
	}

	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-storage-condition-tab-content/div/div[2]/p-select/span")
	WebElement StorageCondition;
	
	public void StorageCondition() {
		StorageCondition.click();
	}
	
	@FindBy(xpath = "//li[@id='seenSeals_1']")
	WebElement StorageCondition1;
	
	public void StorageCondition1() {
		StorageCondition1.click();
	}
	
	@FindBy(xpath = "//input[@id='sealDiscrepancy']")
	WebElement sealDiscrepancy;
	
	public void sealDiscrepancy(String key) {
		sealDiscrepancy.sendKeys(key);
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-cargo-stuffing-tab-content/div/div/p-select/span")
	WebElement packing;

	public void packing_Yes() {
		packing.click();
	}

	@FindBy(xpath = "//li[@id='seenSeals_2']")
	WebElement packing1;
	
	public void packing1() {
		packing1.click();
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-cargo-stuffing-tab-content/div/div[2]/p-select/span")
	WebElement cargo_stuffed;
	
	public void cargo_stuffed() {
		cargo_stuffed.click();
	}
	
	@FindBy(xpath = "//li[@id='seenSeals_2']")
	WebElement cargo_stuffed1;
	
	public void cargo_stuffed1() {
		cargo_stuffed1.click();
	}


// Part 3 Cause of Damage & Additional Comments
	
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-cause-of-damage-tab-content/div/div/p-select/span")
	WebElement CauseofDamage;
	
	
	public void CauseofDamage() {
		CauseofDamage.click();
	}
	
	@FindBy(xpath = "//li[@id='containerLoaded_2']")
	WebElement CauseofDamage2;
	
	public void CauseofDamage2() {
		CauseofDamage2.click();
	}
	
	@FindBy(xpath = "//input[@placeholder='Enter liability assignment']")
	WebElement liabilityassignment;
	
	public void liabilityassignment(String key) {
		liabilityassignment.sendKeys(key);
	}
	
	
	@FindBy(xpath = "//input[@placeholder='Enter quantify extent of cargo damage %']")
	WebElement quantifyextentofcargodamage;
	
	public void quantifyextentofcargodamage(String key) {
		quantifyextentofcargodamage.sendKeys(key);
	}
	
	@FindBy(xpath = "//input[@id='estFinancialLoss']")
	WebElement estFinancialLoss;
	
	public void estFinancialLoss(String key) {
		estFinancialLoss.sendKeys(key);
	}
	
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-damage-prevention-tab-content/div/div/app-survey-custom-editor/div/p-editor/div/div[2]/div[1]")
	WebElement AdditionalComments;
	
	public void AdditionalComments(String key) {
		AdditionalComments.sendKeys(key);
	}
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-surveyor-conclusion-tab-content/div/div/app-survey-custom-editor/div/p-editor/div/div[2]/div[1]")
	WebElement Conclusion;
	
	public void Conclusion(String key) {
		Conclusion.sendKeys(key);
	}
	
	
	
	
	@FindBy(xpath = "/html/body/app-root/app-surveyor-survey-review/div/div[2]/div/div[2]/div[1]/div[3]/div/app-surveyor-survey-tab-content/div/div/app-methodology-tab-content/div/div/app-survey-custom-editor/div/p-editor/div/div[2]/div[1]")
	WebElement Methodology;
	
	public void Methodology(String key) {
		Methodology.sendKeys(key);
	}
	
	
	@FindBy(xpath = "//input[@placeholder='Enter ground survey conducted by']")
	WebElement groundSurvey;
	
	
	public void groundSurvey(String key) {
		groundSurvey.sendKeys(key);
	}
	
	
	@FindBy(xpath = "//input[@placeholder='Enter report created by']")
	WebElement reportcreatedby;
	
	public void reportcreatedby(String key) {
		reportcreatedby.sendKeys(key);
	}


	
	// sUBMIT 
	
	
	@FindBy(xpath = "//span[normalize-space()='Submit']")
	WebElement Submit;
	
	public void Submit() {
		Submit.click();
	}

















}

	


