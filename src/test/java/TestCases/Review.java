package TestCases;

import java.util.Random;

import org.testng.annotations.Test;
import PageObject.Login;
import PageObject.Reviewe;
import PageObject.ShipingAccountSetup;
import PageObject.YopmailPage;
import PageObject.inviteSurveyour;

public class Review extends BaseClass {
	

	@Test
	public void Reviewer() throws InterruptedException {
		
		
		Login l1 = new Login(driver);
		
		l1.Email("jenish.admin@yopmail.com");
		
		l1.Password("Admin@123");
		
		l1.Remember_Me();
		
		l1.Log();
		
		Thread.sleep(3000);
		
		Reviewe r1 = new Reviewe(driver);
		r1.Reviewers();
		
		r1.Invite_reviewer();
		
		r1.Reviewer_name();
		
		Random r = new Random();
	
		int run = r.nextInt(1000);
		
		r1.enterRandomEmail("test" + run + "@yopmail.com");
		
		r1.enterRandomMobile();
		
		r1.Invite_button();
	
		inviteSurveyour i1 = new inviteSurveyour(driver);
		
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
		
		
	ShipingAccountSetup SA = new ShipingAccountSetup(driver);
		
		SA.NewPassword("Admin@1234");
		
		SA.ConfirmPassword("Admin@1234");
		
		SA.Submit();

		
	}
	

}
