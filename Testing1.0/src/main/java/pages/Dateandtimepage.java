package pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibrary.Baselibrary;

public class Dateandtimepage extends Baselibrary
{
	
	public Dateandtimepage()
	{
		PageFactory.initElements(driver, this);
		
	}
	
	
	@FindBy(css="a[href=\"/date_pickers\"]")
	private WebElement dateandtime;
	
	@FindBy(id="date")
	private WebElement date;
	
	@FindBy(id="time")
	private WebElement time;
	
	@FindBy(id="datetime")
	private WebElement datetime;
	
	@FindBy(id="month")
	private WebElement month;
	
	@FindBy(id="week")
	private WebElement week;
	
	
	
	public void opendatetimepage()
	{
		openHomePage();
		scrollToElement(dateandtime);
		waitforclickability(dateandtime);
	}
	
	
	public void filldetails()
	{
		date.sendKeys("12", Keys.TAB, "23", Keys.TAB, "2026");
		//date.sendKeys("12232026");
		//System.out.println("Value: " + date.getAttribute("value"));
		
		time.sendKeys("0230PM");
		System.out.println(time.getText());
		
		datetime.sendKeys("12232026",Keys.TAB,"0230PM");
		month.sendKeys("07062002");
		week.sendKeys("49","2026");
		
		
		
		
	}

}
