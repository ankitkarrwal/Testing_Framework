package test;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.Baselibrary;
import basetest.Basetest;
import pages.Hoverspage;

public class Hoverstest extends Basetest
{
	
	Hoverspage obj;
	
	@BeforeTest
	public void openurl()
	{
		//launchbrowser("chrome");
		obj= new Hoverspage();
	}
	
	@Test(priority = 1, enabled = true)
	public void openhoverpage()
	{
		obj.openhoverspage();
	}
	
	@Test(priority = 2, enabled= true)
	public void getuserdetails() throws InterruptedException
	{
		obj.userdetails();
	}
	

}
