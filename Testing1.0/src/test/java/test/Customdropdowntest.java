package test;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.Baselibrary;
import basetest.Basetest;
import pages.Customdropdownpage;

public class Customdropdowntest extends Basetest
{
	
	Customdropdownpage obj;
	
	@BeforeTest
	public void launchurl()
	{
		//launchbrowser("chrome");
		obj= new Customdropdownpage();
	}
	
	
	@Test(priority = 1,enabled = true)
	public void opendropdownpage()
	{
		obj.opendropdownpage();
	}
	
	@Test(priority = 2,enabled = true)
	public void choosefruit() throws InterruptedException
	{
		obj.selectfruit();
	}

}
