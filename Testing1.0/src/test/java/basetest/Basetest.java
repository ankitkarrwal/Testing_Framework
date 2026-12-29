package basetest;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import baselibrary.Baselibrary;

public class Basetest extends Baselibrary
{
	    //@BeforeSuite
	    //public void setupSuite()
        {
	      //launchbrowser("firefox");
	    }

	    //@AfterSuite
	    //public void tearDownSuite() 
	    {
	        //quitbrowser();
	    }
	    
	    
	    @Parameters("browser")
	    @BeforeTest
	    public void setupsuite(String browser)
	    {
	    	 System.out.println("Starting browser: " + browser);
	         launchbrowser(browser);
	    	
	    }
	    
	    @AfterTest
	    public void tearDownSuite() 
	    {
	        quitbrowser();
	    }
	    
	    
	    
	    
	    

}
