package TestCases;

import org.testng.annotations.Test;

import PageObject.Login;
import PageObject.OTP;

public class OTPBypass extends BaseClass {
	
	
	@Test
	public void OTPBypas() throws InterruptedException {
		
		
		Login l1 = new Login(driver);
		
		l1.Email("jenish.admin@yopmail.com");
		
		l1.Password("Admin@123");
		
		l1.Remember_Me();
		
		l1.Log();
		
		
		OTP o1 = new OTP(driver);
		
		o1.jaLogo();
		
		o1.Profile();
		
		o1.Status();
		
		o1.UpdateProfile();
		
		Thread.sleep(5000);
		
		o1.DownArrow();
		
		Thread.sleep(2000);
		
		o1.Logout();
		
		System.out.println("Logout Successfully");
		
		l1.Email("jenish.admin@yopmail.com");
		
		l1.Password("Admin@123");
		
		l1.Remember_Me();
		
		l1.Log();
		
		
		
		
		
		
	}

}
