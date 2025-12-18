package TestCases;

import java.util.Random;
import org.testng.Assert;
import org.testng.annotations.Test;
import PageObject.AccoutSetup;
import PageObject.Login;
import PageObject.ShippingLineMailCode;
import PageObject.YopmailPage;

public class ShiplineMailCode {

	public class ShipingLineUserTest extends BaseClass {

		@Test
		public void ShippingLineUser() throws InterruptedException {

			Login l1 = new Login(driver);
			l1.Email("jenish.admin@yopmail.com");
			l1.Password("Admin@123");
			l1.Remember_Me();
			l1.Log();

			ShippingLineMailCode shipingLineUser = new ShippingLineMailCode(driver);

			shipingLineUser.clickOnShippingLineMenu();

			shipingLineUser.clickOnShippingLineViewButton();

			shipingLineUser.clickOnUsersMenu();

			shipingLineUser.clickOnAddUserButton();

			shipingLineUser.enterUserName("Test User");

			Random r = new Random();
			int run = r.nextInt(1000);

			shipingLineUser.enterUserEmail("test" + run + "@yopmail.com");

			shipingLineUser.selectCountry("India");

			shipingLineUser.enterPhoneNumber("874" + run + "1275555");

			shipingLineUser.selectAccessLevel();

			shipingLineUser.clickOnInviteUserButton();

			shipingLineUser.clickOnResendInvitationButton();
			
			// Verify the toaster message
			
			String toastText = shipingLineUser.getToasterMessage();
			Assert.assertTrue(toastText.contains("Invitation sent successfully"), 
			    "Toaster message did not contain expected text! Actual: " + toastText);


			shipingLineUser.switchToYopmail();

			YopmailPage yp = new YopmailPage(driver);

			yp.enterEmail("test" + run + "@yopmail.com");

			yp.clickCheckInbox();

			Thread.sleep(5000);

			yp.clickRefreshButton();

			Thread.sleep(5000);

			yp.openInvitationEmail();

			yp.clickActivationLink();
			
			Thread.sleep(3000);
			// Switch to the new window opened

			for (String handle : driver.getWindowHandles()) {
				driver.switchTo().window(handle);
			}
			System.out.println("Now in Activation tab: " + driver.getTitle());
			
			AccoutSetup acc = new AccoutSetup(driver);
			
			
			Thread.sleep(3000);
			
			acc.NewPassword("Admin@1234");
			
			Thread.sleep(3000);

			acc.ConfirmPassword("Admin@1234");

			acc.SubmitClick();

		}

	}

}
