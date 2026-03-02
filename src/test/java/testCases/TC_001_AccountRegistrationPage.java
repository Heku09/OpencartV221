package testCases;

import org.testng.Assert;

import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC_001_AccountRegistrationPage extends BaseClass {
	
	
	
	@Test
	public void verify_account_registration() {
		
		logger.info("******  Starting the TC_001_AccountRegistrationPage ***** "); //to get logs
		
		try {
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		logger.info("Clicking on the My account link");
		
		hp.clickRegister();
		logger.info("Clicking on the My Register ");
		

		AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
		
		regpage.setFirsName(randomeString().toUpperCase());
		regpage.setLastName(randomeString().toUpperCase());
		regpage.setEmail(randomeString() + "@gmail.com");
		regpage.setTelephone(randomeNumberString());
		
		//Alphanumeric values
		final String password=randomeAlphanumeric();
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);
		regpage.clickAgree();
		regpage.clickContinue();
		
		logger.info("***** validating the expected message *****");
		String confirmmsg=regpage.getConfirmationMsg();
		Assert.assertEquals(confirmmsg, "Your Account Has Been Created!");
	
		}
		catch(Exception e) {
			logger.error("Test failed");
			logger.debug("Debug logs");
		}
		
		// Sometimes the assertion cannot log so this debug and error info is not triggering in the logs file so use If-else block instead
		//catch(Exception e){
		//	logger.error("Test is failed");
		//	logger.debug("Debug files");
		//	Assert.fail();
		//} 
		
		logger.info("**** TC_001_AccountRegistrationPage test finished *****");
	}
		

}
