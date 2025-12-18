package TestCases;

import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import PageObject.ChatModule;
import PageObject.ImpersonateLogin;
import PageObject.Login;
import PageObject.SURVEY;
import PageObject.ShippingLine;
import PageObject.YopmailPage;
import PageObject.inviteSurveyour;


public class SSRChatReview  extends BaseClass {
	
	@Test
	public void Survey() throws InterruptedException {
		
		Login l1 = new Login(driver);
		l1.Email("jenish.admin@yopmail.com");
		l1.Password("Admin@123");
		l1.Remember_Me();
		l1.Log();
		
		
		ChatModule c1 = new ChatModule(driver);
		c1.Survey();
		c1.View();
		c1.Chat();
		c1.SendMessage();
		
	}
	
	@Test
	public void SendMessage() throws InterruptedException {
		Login l1 = new Login(driver);
		l1.Email("jenish.admin@yopmail.com");
		l1.Password("Admin@123");
		l1.Remember_Me();
		l1.Log();
		
		
		ChatModule c1 = new ChatModule(driver);
		c1.Surveyor();
		c1.Chat();
		c1.SendMessage();
		
	}
	
	
	@Test
	public void impersonateFlow() throws InterruptedException {
		

		// Login Flow

		Login l1 = new Login(driver);
		l1.Email("super.automation@yopmail.com");
		l1.Password("Kunal@1234");
		l1.Remember_Me();
		l1.Log();

		// Shipping Line Flow

		ShippingLine sl1 = new ShippingLine(driver);
		sl1.Shiping();
		sl1.LastPage();
		sl1.View_Data();
		sl1.User();
		Thread.sleep(1000);
		sl1.Impersonates();

		Thread.sleep(2000);

		ImpersonateLogin Imp1 = new ImpersonateLogin(driver);
		Imp1.create_survey();
		int randonNumber = new Random().nextInt(100000);
		Imp1.Closebtn();
		Thread.sleep(2000);
		Imp1.billoflanding("RDJP" + randonNumber + "1");
		Imp1.casemanagemetref("Testing321qq@");
		Thread.sleep(2000);
		Imp1.Claimant();
		Thread.sleep(2000);
		Imp1.Incidents();
		Imp1.Survey();
		Imp1.LotsOfDetials();
		Imp1.Date();
		Thread.sleep(2000);
		Imp1.selectDate();
		Imp1.survey_instructor("Package is of SA Cargo and you have to send it to the Other Side of the State");
		Imp1.survey_address("B203 North Chicago and New Yourk Parcel Should be Delvier");
		Imp1.selectCountry();
		Imp1.searchBox_country("India");
		Imp1.Selected_Country();
		Thread.sleep(2000);
		Imp1.city();
		Thread.sleep(2000);
		Imp1.selected_city();
		Thread.sleep(2000);
		Imp1.majorincidentref("Accident throuhg Water Shipping");
		Thread.sleep(2000);
		Imp1.Quality_check();
		Thread.sleep(5000);
		Imp1.selectcontainertype();
		Thread.sleep(5000);
		Imp1.selectedcontainertype();
		Thread.sleep(2000);
		Imp1.Select_reefer_service();
		Thread.sleep(2000);
		Imp1.SelectedReferServices();
		Thread.sleep(2000);
		Imp1.Container("AAAA" + randonNumber + "85");
		Thread.sleep(2000);
		Imp1.select_Comodiy();
		Thread.sleep(2000);
		Imp1.Commodity_Selection();
		Thread.sleep(2000);
	//	Imp1.CantFindMatch();
	//	Thread.sleep(2000);
	//	Imp1.CargoDesc("Total amount is 10000 $");
	//	Thread.sleep(2000);
		Imp1.Price("2000");
		Thread.sleep(2000);
		Imp1.Quantity("2000");
		Thread.sleep(4000);

		// All Paths Changed
		Imp1.Origins();
		Thread.sleep(2000);
		Imp1.SelectedOrigin();
		Thread.sleep(2000);
		Imp1.Destination();
		Thread.sleep(2000);
		Imp1.Selected_Destination();
		Thread.sleep(2000);
		Imp1.Select_date();
		Thread.sleep(2000);
		Imp1.selected_Date();
		Thread.sleep(2000);
		Imp1.vesselName("ASDF1200");
		Thread.sleep(2000);
		Imp1.VoyageNumber("Qwerty2121");
		Thread.sleep(2000);
		Imp1.Add_Party();
		Imp1.PartyName();
		Imp1.PartySelection();
		Imp1.CompanyName("Testing Ltd");
		Thread.sleep(2000);
		Imp1.uploadFilesToAllDivs();
		Thread.sleep(4000);
		Imp1.newSurvey();
		Thread.sleep(2000);
		Imp1.Submit();

		SURVEY s1 = new SURVEY(driver);
		Thread.sleep(2000);
		s1.Checkbox();
		Thread.sleep(2000);
		s1.SendSurvey();
		Thread.sleep(2000);
		s1.Survey();
		Thread.sleep(2000);
		Imp1.ClickOnID();
		Thread.sleep(2000);
		Imp1.ExitImpersonate();
		Thread.sleep(2000);
		

	    inviteSurveyour i1 = new inviteSurveyour(driver);
	    i1.switchToYopmail();
		
		YopmailPage y1 = new YopmailPage(driver);
		y1.enterEmail("blue@yopmail.com");
		y1.clickCheckInbox();
		Thread.sleep(5000);
		y1.clickRefreshButton();
		Thread.sleep(5000);
		driver.switchTo().frame("ifmail");
		WebElement emailBody = driver.findElement(By.xpath("//body"));
		String actualEmailText = emailBody.getText();
		String expectedMessage = " has created a new survey and assigned it to you";

		Assert.assertTrue(actualEmailText.contains(expectedMessage),
		        "❌ Expected email text not found! Actual text: " + actualEmailText);

		System.out.println("✅ Email verification successful: QATESTERS " + expectedMessage);

		driver.switchTo().defaultContent();
		
		
	}

}
