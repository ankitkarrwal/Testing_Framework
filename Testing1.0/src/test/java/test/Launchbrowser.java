package test;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.Baselibrary;

public class Launchbrowser extends Baselibrary
{
	@BeforeTest
	public void launchurl()
	{
		launchbrowser("chrome");
	}
	
	
	@Test
    public void verifyTitle() {

        System.out.println(driver.getTitle());
    }

}
