package test;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.Baselibrary;
import basetest.Basetest;
import pages.Dateandtimepage;

public class Dateandtimetest extends Basetest
{
	Dateandtimepage obj;
	
	
	@BeforeTest
	public void launchurl()
	{
		//launchbrowser("chrome");
		obj=new Dateandtimepage();
	}
	
	
	@Test(priority = 1,enabled =true)
	public void openpage()
	{
		obj.opendatetimepage();
	}
	
	@Test(priority = 2,enabled = true)
	public void filldetails()
	{
		obj.filldetails();
	}

}
