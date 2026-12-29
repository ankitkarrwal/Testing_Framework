package test;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import basetest.Basetest;
import pages.Autocompletepage;

public class Autocompletetest extends Basetest
{
	
	Autocompletepage obj;
	
	@BeforeTest
	public void launchurl()
	{
		obj= new Autocompletepage();
	}
	
	
	@Test(priority = 1,enabled=true)
	public void openpage()
	{
		obj.openautocompletepage();
	}
	
	@Test(priority = 2,enabled = true)
	public void selectvalue() throws InterruptedException
	{
		obj.selectfruit();
	}
	
	@Test(priority = 3, enabled = true)
	public void raandom() throws InterruptedException
	{
		obj.enterrandomentry();
	}

}
