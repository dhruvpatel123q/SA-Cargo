package TestCases;

import org.testng.annotations.Test;

import PageObject.Login;
import PageObject.SURVEY;

public class LoginFlow extends BaseClass {
	
	@Test
	public void LoginPage() throws InterruptedException {
		
		Login l1 = new Login(driver);
		l1.Email("super.automation@yopmail.com");
		l1.Password("Kunal@1234");
		l1.Remember_Me();
		l1.Log();
		
		SURVEY s1  = new SURVEY(driver);
		s1.Checkbox();
	}
	

	
	

}
