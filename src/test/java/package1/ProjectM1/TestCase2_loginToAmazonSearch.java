package package1.ProjectM1;

import org.testng.annotations.Test;

import utility.BaseClass;

public class TestCase2_loginToAmazonSearch extends BaseClass
{
	
	       @Test
	       
	       public void vslidCredentiald() throws InterruptedException
	    	  {
	    		  Homepage hompage=new Homepage(driver);
	    		  try {
	    			  hompage.clickOnContinueShoppingButton();
	    			  hompage.hoverOverOnAccountList(driver);
	    				}
	    				catch(Exception e){
	    					hompage.hoverOverOnAccountList(driver);
	    				}
	    		 
	    		  hompage.clickToSignIn();
	    		  
	    		  LoginPage loginpage=new LoginPage(driver);
	    		  loginpage.enteruser();
	    		  loginpage.Clickcontinue();
	    		  loginpage.Enterpass();
	    		  loginpage.ClickSubmit();
	    		  
	    		 
	    		  
	    		 
	    		  
	    	  }
	       
	       
}
