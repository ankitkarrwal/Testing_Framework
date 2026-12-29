package test;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.Baselibrary;
import basetest.Basetest;
import pages.Geolocationpage;

public class Geolocationtest extends Basetest
{
	Geolocationpage obj;
	
	
	@BeforeTest
	public void launchurl()
	{
		
		chromepermission();
		//launchbrowser("chrome");
		//chromepermission();
		obj= new Geolocationpage();
	}
	
	
	@Test(priority = 1, enabled= true)
	public void opengeopage()
	{
		obj.opengeolocation();
	}
	
	@Test(priority=2, enabled= true)
	public void getgeolocation() throws InterruptedException
	{
		obj.locateme();
	}

}
