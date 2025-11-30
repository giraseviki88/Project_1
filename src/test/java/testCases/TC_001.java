package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegisterPage;
import testBase.BaseClass;

public class TC_001 extends BaseClass {
	@Test(groups= {"sanity"},priority = 1)
	public void register()
	{
		logger.info("Home page is Started");
		HomePage hm = new HomePage(driver);
		hm.registercl();
		logger.info("Register page is started");
		
		RegisterPage rp = new RegisterPage(driver);
		rp.firstName("viki");
		rp.lastName("girase");
		rp.addressName("G-LIG");
		rp.cityName("NDB");
		rp.stateName("MH");
		rp.zipcodeNum("425412");
		rp.phoneNum("9011956795");
		rp.ssnName("vgg");
		rp.usernameName("Viki12345");
		rp.custPass("Viki1234");
		rp.confPass("Viki12345");
		rp.clickRegister();
	    logger.info("Register is End");
		
	}
	@Test(groups= {"sanity"},priority = 2)
	public void register01()
	{
		HomePage hm = new HomePage(driver);
		hm.registercl();
		
		RegisterPage rp = new RegisterPage(driver);
		rp.firstName("");
		rp.lastName("girase");
		rp.addressName("G-LIG");
		rp.cityName("NDB");
		rp.stateName("MH");
		rp.zipcodeNum("425412");
		rp.phoneNum("9011956795");
		rp.ssnName("vgg");
		rp.usernameName("Viki123");
		rp.custPass("Viki123");
		rp.confPass("Viki123");
		rp.clickRegister();
		
	}

}
