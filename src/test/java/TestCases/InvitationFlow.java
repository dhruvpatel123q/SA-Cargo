package TestCases;

import java.util.Random;

import org.testng.annotations.Test;
import PageObject.Login;
import PageObject.ShipingAccountSetup;
import PageObject.YopmailPage;
import PageObject.inviteSurveyour;

public class InvitationFlow  extends BaseClass {
	
	 @Test
	 public void Invitation() throws InterruptedException {
		
		 	Login l1 = new Login(driver);
			l1.Email("jenish.admin@yopmail.com");
			l1.Password("Admin@123");
			l1.Remember_Me();
			l1.Log();
	 			
			inviteSurveyour i1 = new inviteSurveyour(driver);
			i1.Surveyors();
			i1.Invite_surveyor();
			Random r = new Random();
			int run = r.nextInt(100);
			i1.Surveyor_name(i1.getRandomEmail()+"Test");
			Thread.sleep(3000);
			i1.Company_name();
			Thread.sleep(3000);
			i1.selectCompany("QA Companies");
			Thread.sleep(3000);
			i1.Email("test" + run + "@yopmail.com");
			Thread.sleep(3000);
			i1.Invite_Surveyor_button();
			Thread.sleep(3000);
			i1.switchToYopmail();
			
			YopmailPage yp = new YopmailPage(driver);
		

			yp.enterEmail("test" + run + "@yopmail.com");

			yp.clickCheckInbox();

			Thread.sleep(5000);

			yp.clickRefreshButton();

			Thread.sleep(5000);

			yp.openInvitationEmail();

			yp.clickActivationLink();
			
			Thread.sleep(3000);
		

			for (String handle : driver.getWindowHandles()) {
				driver.switchTo().window(handle);
			}
			System.out.println("Now in Activation tab: " + driver.getTitle());
			
		
		i1.CountryDropdown();
		
		Thread.sleep(2000);
		
		i1.selectCountry("India");
		
		i1.CityDropdown();
		
		Thread.sleep(2000);
		
		i1.selectCity("Ahmedabad");
		
		i1.PhoneNumber("874" + run + "1258");
		
		i1.Address("Flat No 123, Building No 45, Some Street, Some Area");
		
		i1.SelectCountries();
		
		i1.selectCountry1("Anguilla");
		
		i1.Submit_button();
		
		ShipingAccountSetup SA = new ShipingAccountSetup(driver);
		
		SA.NewPassword("Admin@1234");
		
		SA.ConfirmPassword("Admin@1234");
		
		}
}

