package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibrary.Baselibrary;

public class Browsepermissionpage extends  Baselibrary
{
	
	public Browsepermissionpage()
	{
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(css="a[href=\"/permissions\"]")
	private WebElement permissions;
	
	@FindBy(id="ask-notifications")
	private WebElement askfornotification;
	
	@FindBy(id="start-camera")
	private WebElement startcamera;
	
	@FindBy(id="stop-camera")
	private WebElement stopcamera;
	
	@FindBy(id="notifications-result")
	private WebElement notificationresult;
	
	@FindBy(id="camera-result")
	private WebElement cameraresult;
	
	@FindBy(id="permission-states")
	private WebElement permisiontable;
	
	@FindBy(id="copy")
	private WebElement copybutton;
	
	@FindBy(id="paste")
	private WebElement pastebutton;
	
	@FindBy(id="clipboard-result")
	private WebElement clipboardresult;
	
	@FindBy(id="clipboard-text")
	private WebElement clipboardtext;
	
	
	
	public void openpermissionpage()
	{
		openHomePage();
		scrollToElement(permissions);
		waitforclickability(permissions);
		
	}
	
	public void  noticationpermission() throws InterruptedException
	{
		waitforclickability(askfornotification);
		chromepermission();
		Thread.sleep(3000);
		System.out.println(notificationresult.getText());
		
	}
	
	public void camerapermission()
	{
		scrollToElement(startcamera);
		waitforclickability(startcamera);
		waitforvisibility(cameraresult);
		System.out.println(cameraresult.getText());
		String result = permisiontable.getText();
		System.out.println(result);
		
	}
	
	
	public void clipboard()
	{
		scrollToElement(copybutton);
		waitforclickability(copybutton);
		clipboardtext.clear();
		waitforclickability(pastebutton);
		System.err.println(clipboardresult.getText());
		
		
	}

}
