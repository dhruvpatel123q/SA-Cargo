package TestCases;


import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;
import PageObject.Surveyour_PAssword_Forgot;
import PageObject.YopmailPage;
import PageObject.inviteSurveyour;

public class Surveyor_Test extends BaseClass {
	
	
	@Test
	public void Surveyor() throws InterruptedException {
		

	    Surveyour_PAssword_Forgot spf = new Surveyour_PAssword_Forgot(driver);

	    spf.Profile();
	    spf.Email("test2insights@yopmail.com");
	    spf.Submit();

	    inviteSurveyour i1 = new inviteSurveyour(driver);
	    i1.switchToYopmail();

	    YopmailPage yp = new YopmailPage(driver);

	    yp.enterEmail("test2insights@yopmail.com");
	    yp.clickCheckInbox();
	    Thread.sleep(5000);
	    yp.clickRefreshButton();
	    Thread.sleep(5000);

	    yp.clickresetLink();   
	    Thread.sleep(3000);

	    List<String> windows = new ArrayList<>(driver.getWindowHandles());

	
	    driver.switchTo().window(windows.get(2));

	    spf.NewPassword("Surveyor@123");
	    Thread.sleep(2000);
	    
	    spf.ConfirmPassword("Surveyor@123");
	    
	    Thread.sleep(2000);
	    
	    spf.Reset();

	    driver.switchTo().window(windows.get(1));
	    
	    Thread.sleep(5000);

	    yp.clickRefreshButton();
	    
	    Thread.sleep(3000);
	    
	    
	    String actualMsg = spf.getSuccessMessage();
		
	    String expectedMsg = "Your account is now secured with the new password that you have set.";
		
	     Assert.assertEquals(actualMsg, expectedMsg, "Success message does not match!");
		
	     System.out.println("Assertion Passed ✅ —  " + expectedMsg +  "(Message matched successfully!)");
	
	     
	}		
	
}
	


