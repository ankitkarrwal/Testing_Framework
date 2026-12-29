package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibrary.Baselibrary;

public class Autocompletepage extends Baselibrary
{
	public Autocompletepage()
	{
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(css = "a[href=\"/autocomplete\"]")
	private WebElement autocomplete;
	
	@FindBy(id="autocomplete")
	private WebElement fruits ;
	
	//@FindBy(id="suggestions")
	//List<WebElement> suggestionslist;
	
	@FindBy(id="selected")
	private WebElement selectedfruit;
	
	
	public void openautocompletepage()
	{
		scrollToElement(autocomplete);
		waitforclickability(autocomplete);
		System.out.println(driver.getTitle());
		System.out.println("Page opens successfully");
	}
	
	
	public void selectfruit() throws InterruptedException
	{
		
		fruits.sendKeys("man");
		Thread.sleep(3000);
		
		List<WebElement> suggestionslist = driver.findElements(By.cssSelector("#suggestions > *"));
		
		for(WebElement fruit : suggestionslist)
		{
			
			String fruitlist = fruit.getText().trim();
			System.out.println(fruitlist);
			
			
			
			if(fruitlist.equalsIgnoreCase("mango"))
			{
				fruit.click();
				waitforvisibility(selectedfruit);
				System.out.println(selectedfruit.getText());
				
			}
			
			break;
			
		}
		
		
	}
	
	public void enterrandomentry() throws InterruptedException
	{
		fruits.clear();
		fruits.sendKeys("man123@#");
		boolean found = false;
		
		Thread.sleep(3000);
		List<WebElement> suggestionslist = driver.findElements(By.cssSelector("#suggestions > *"));
		
		for(WebElement fruit : suggestionslist)
		{
			
			String fruitlist = fruit.getText().trim();
			System.out.println(fruitlist);
			
			
			
			if(fruitlist.equalsIgnoreCase("mango"))
			{
				fruit.click();
				waitforvisibility(selectedfruit);
				System.out.println(selectedfruit.getText());
				 found= true;
				
			}
			
		}
		

		
		
			if(found==false)
			{
				System.out.println("No fruit found " +selectedfruit.getText());
			}
			
		
		
		
		
		
	}

}
