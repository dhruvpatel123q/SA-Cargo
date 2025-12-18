package TestCases;

import java.util.concurrent.TimeoutException;

import org.testng.annotations.Test;

import PageObject.Login;
import PageObject.ShippingLine;


public class ShippingLineFlow extends BaseClass{
	
	@Test
	public void LoginPage() throws InterruptedException, TimeoutException {
		
		//Login Flow
		
		Login l1 = new Login(driver);
		l1.Email("jenish.admin@yopmail.com");
		l1.Password("Admin@123");
		l1.Remember_Me();
		l1.Log();
		
		// Shipping Line Flow
		
		ShippingLine sl1 = new ShippingLine(driver);
		sl1.Shiping();
		sl1.LastPage();
		sl1.View_Data();
		sl1.User();
		sl1.Impersonates();
		
	}

}
