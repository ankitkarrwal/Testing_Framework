package pages;

import static org.testng.Assert.assertEquals;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Factory;

import baselibrary.Baselibrary;

public class Geolocationpage extends Baselibrary 
{
	public Geolocationpage()
	{
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(css= "a[href=\"/geolocation\"]")
	private WebElement geolocation;
	
	@FindBy(css="p[id=\"demo\"]")
    private WebElement description;	
	
	@FindBy(css="button[onclick=\"getLocation()\"]")
	private WebElement whereami;
	
	@FindBy(xpath = "//button[text()='Where am I?']")
	private WebElement where;
	
	@FindBy(id="lat-value")
	private WebElement lat;
	
	@FindBy(id="long-value")
	private WebElement longitude;
	
	@FindBy(css="a[href=\"http://maps.google.com/?q=30.676,76.74078\"]")
	private WebElement maplink;
	
	public void opengeolocation()
	{
		openHomePage();
		scrollToElement(geolocation);
		waitforclickability(geolocation);
		
		//check description
		String actualdescription = description.getText();
		
		String expecteddescription = "Click the button to get your current latitude and longitude";
		
		assertEquals(expecteddescription, actualdescription);
		System.out.println("Description matches = " + actualdescription);
			
		
	}
	
	public void locateme() throws InterruptedException
	{
		((ChromiumDriver) driver).executeCdpCommand("Browser.grantPermissions", Map.of(
		        "permissions", List.of("geolocation")));
		    System.out.println("Permission granted for: " + driver.getCurrentUrl());
		
		//waitforclickability(whereami);
		//chromepermission();
		
		//whereami.click();
		
		    Thread.sleep(3000);
		    whereami.click(); 
		
		
		System.out.println("click successful");
		waitforvisibility(lat);
		double actuallat = Double.parseDouble(lat.getText());
		
		
		waitforvisibility(longitude);
		double actuallong = Double.parseDouble(longitude.getText());
		
		System.out.println("Lat :"+ actuallat);
		System.out.println(("Long :"+actuallong));
		
		double expectedlat = 30.676;
		double expectedlong = 76.74078;
		
		
		
		assertEquals(expectedlat, actuallat);
		assertEquals(expectedlong, actuallong);
			
		
	}
	
	

}
