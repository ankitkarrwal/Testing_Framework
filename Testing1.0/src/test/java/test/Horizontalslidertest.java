package test;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.Baselibrary;
import basetest.Basetest;
import pages.Horizontalsliderpage;

public class Horizontalslidertest extends Basetest
{
	
	Horizontalsliderpage obj;
	
	@BeforeTest
	public void launchurl()
	{
		//launchbrowser("chrome");
		obj= new Horizontalsliderpage();
	}
	
	@Test(priority = 1 ,enabled= true)
	public void opensliderpage()
	{
		obj.openhorizontalsliderpage();
		
	}
	
	@Test(priority = 2, enabled=true)
	public void slidetheslider()
	{
		obj.slider();
	}

}
