package test;

import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.Baselibrary;
import basetest.Basetest;
import pages.Browsepermissionpage;

public class Browserpermissiontest extends Basetest
{
	Browsepermissionpage obj;
	
	@BeforeTest
	public void launchurl()
	{
		chromepermission();
		//launchbrowser("chrome");
		obj= new Browsepermissionpage();
	}
	
	@Test(priority = 1,enabled=true)
	public void openpermissionpage()
	{
		obj.openpermissionpage();
	}
	
	@Test(priority = 2,enabled=true)
	public void notificationpermisiion() throws InterruptedException
	{
		
		obj.noticationpermission();
	}
	
	@Test(priority = 3,enabled=true)
	public void camerapermission()
	{
		obj.camerapermission();
	}
	
	@Test(priority = 4,enabled=true)
	public void clipboard()
	{
		obj.clipboard();
	}

}
