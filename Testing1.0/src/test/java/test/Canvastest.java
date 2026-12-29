package test;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import basetest.Basetest;
import pages.Canvaspage;

public class Canvastest extends Basetest
{
	Canvaspage obj;
	
	@BeforeTest
	public void launchurl()
	{
		obj= new Canvaspage();
		
	}
	
	
	@Test(priority = 1,enabled=true)
	public void openpage()
	{
		obj.opencanvaspage();
		
	}
	
	@Test(priority = 2,enabled=true)
	public void draw() throws InterruptedException
	{
		obj.drawoncanvas();
	}
	

}
