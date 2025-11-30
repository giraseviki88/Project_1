package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.MyaccountPage;
import testBase.BaseClass;

public class TC_002  extends BaseClass{

	
@Test (groups = {"regression"})

public void login()
{  
	try {
		HomePage hm=new HomePage(driver);
		
		  hm.setUsername(p.getProperty("username"));
		  hm.setPassword(p.getProperty("password"));
		  hm.clicklogin();
		  
		  MyaccountPage macc=new MyaccountPage(driver);
		
          boolean targetPage = macc.isMyaccountPageexist();
         Assert.assertTrue(targetPage, "Welcome viki girase");
         
     } catch (Exception e) {
         
         Assert.fail("Test case failed due to exception: " + e.getMessage());
     }

   			
	}
	
}



