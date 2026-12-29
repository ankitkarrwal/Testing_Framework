package pages;

import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibrary.Baselibrary;

public class Customdropdownpage extends Baselibrary

{
	public Customdropdownpage()
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="a[href=\"/custom_dropdown\"]")
	private WebElement dropdownpage;
	
	@FindBy(id="fruit-combo")
	private WebElement fruitcombo;
	
	@FindBy(id="fruit-listbox")
	List<WebElement> fruitlist;
	
	@FindBy(id="result")
	private WebElement result;
	
	
	public void opendropdownpage()
	{
		openHomePage();
		scrollToElement(dropdownpage);
		waitforclickability(dropdownpage);
	}
	
	
	public void selectfruit() throws InterruptedException
	{
		waitforclickability(fruitcombo);
		
		for(WebElement list :fruitlist)
		{
			System.out.println(list.getText());
		}
		
	     fruitcombo.sendKeys(Keys.ARROW_DOWN);
	     //fruitcombo.sendKeys(Keys.ARROW_DOWN);
	     
	     fruitcombo.sendKeys(Keys.ENTER);
	     
	     waitforvisibility(result);
	     System.out.println(result.getText());
	     
	     
	     //try to select disable fruit
	     
	     waitforclickability(fruitcombo);
	     
	     fruitcombo.sendKeys(Keys.ARROW_DOWN);
	     fruitcombo.sendKeys(Keys.ARROW_DOWN);
	     fruitcombo.sendKeys(Keys.ARROW_DOWN);
	     fruitcombo.sendKeys(Keys.ENTER);
		
	     waitforvisibility(result);
	     System.out.println(result.getText());
		
	}
	
	

}
