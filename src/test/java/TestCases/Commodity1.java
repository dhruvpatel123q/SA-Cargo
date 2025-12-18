package TestCases;

import org.testng.annotations.Test;
import PageObject.Login;
import PageObject.Commodity;

public class Commodity1  extends BaseClass {
	

	@Test
	public void Commodityy() throws InterruptedException {
		
		Login l1 = new Login(driver);
		l1.Email("jenish.admin@yopmail.com");
		l1.Password("Admin@123");
		l1.Remember_Me();
		l1.Log();
		
		Thread.sleep(3000);
		
		Commodity c1 = new Commodity(driver);
		c1.CommodityCat();
		Thread.sleep(2000);
		c1.AddCommodityCat();
		Thread.sleep(2000);
		c1.CommodityName("Electronics");
		Thread.sleep(2000);
		c1.Submit();
		Thread.sleep(2000);
			
		
		
		
	
	
	}
	

}
