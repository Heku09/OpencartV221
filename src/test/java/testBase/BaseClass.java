package testBase;

import java.time.Duration;


import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;  

public class BaseClass {
	
public WebDriver driver;
public Logger logger;
	
	@BeforeClass
	public void setUp() {
		
		logger=LogManager.getLogger(this.getClass());  // log4j2 will be used in the test case logger.info() as this is been inherited there.
		
		driver=new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://tutorialsninja.com/demo/");
	}
	
	@AfterClass
	public void tearDown() {
		driver.quit();
	}
	
	public String randomeString() {
    	String generatedString=RandomStringUtils.randomAlphabetic(5);
		return generatedString;
    }
    
    public String randomeNumberString() {
    	String generatedNumber=RandomStringUtils.randomNumeric(5);
    	return generatedNumber;
    }
    
    public String randomeAlphanumeric() {
    	String generatedAlphaNumeric=RandomStringUtils.randomAlphabetic(5);
    	return generatedAlphaNumeric;
    }

}
