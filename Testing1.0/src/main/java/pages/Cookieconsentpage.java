package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibrary.Baselibrary;

public class Cookieconsentpage extends Baselibrary
{
	
	public Cookieconsentpage()
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="a[href=\"/cookie_consent\"]")
	private WebElement cookieconsent;
	
	@FindBy(id="reset-consent")
	private WebElement resetconsent;
	
	@FindBy(id="accept-all")
	private WebElement acceptall;
	
	@FindBy(id="reject-all")
	private WebElement rejectall;
	
	@FindBy(id="customize")
	private WebElement customize;
	
	@FindBy(id="save-settings")
	private WebElement savesettings;
	
	
	
	public void opencookiepage()
	{
		scrollToElement(cookieconsent);
		waitforclickability(cookieconsent);
		
	}

}
