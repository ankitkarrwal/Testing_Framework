package test;

import java.io.IOException;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.Baselibrary;
import basetest.Basetest;
import pages.Websocket;

public class Websockettest extends Basetest
{
	
	Websocket obj;
	
	@BeforeTest
	public void launchurl()
	{
		//launchbrowser("Chrome");
		obj = new Websocket();
		
	}
	
	@Test(priority = 1, enabled = true)
	public void clickwebsocket()
	{
		obj.openpage();
		obj.checkdescription();
	}
	
	@Test(priority = 2, enabled = false)
	public void connectwebsocket() throws InterruptedException
	{
		obj.connectwebsocket();
	}
	
	@Test(priority = 3, enabled = false)
	public void connectionbrake() throws InterruptedException
	{
		obj.checkconnectionbrake();
	}
	
	@Test(priority = 4, enabled = false)
	public void longchar() throws InterruptedException
	{
		obj.longcharacter();
	}
	
	@Test(priority = 5, enabled = true)
	public void checkresponse() throws InterruptedException, IOException
	{
		obj.sendresonseandcheck();
	}

}
