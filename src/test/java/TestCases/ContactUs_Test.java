package TestCases;

import java.util.Random;
import org.testng.annotations.Test;
import PageObject.Contact_US;
import PageObject.Login;

public class ContactUs_Test extends BaseClass {
	
	@Test
	public void contactus() throws InterruptedException {
		
		Login l1 = new Login(driver);
		l1.Email("jenish.admin@yopmail.com");
		l1.Password("Admin@123");
		l1.Remember_Me();
		l1.Log();
		
		Contact_US c1 = new Contact_US(driver);
		c1.Contact_us();
		c1.Contacttext();
		c1.Message("Jenish");
		Random random = new Random();
		int num = random.nextInt(10000);
		c1.Email("test" + num + "@yopmail.com");	
		c1.Country();
		Thread.sleep(3000);
		c1.selectCountry("India");
		Thread.sleep(3000);
		c1.Message_box("This is a test message.");
		c1.uploadFile("C:\\Users\\IPS-64\\Downloads\\Application (1).pdf");
		c1.Submit();
		
	}

}
