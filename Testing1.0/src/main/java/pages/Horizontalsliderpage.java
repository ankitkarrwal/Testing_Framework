package pages;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibrary.Baselibrary;

public class Horizontalsliderpage extends Baselibrary
{
	public Horizontalsliderpage()
	{
		PageFactory.initElements(driver, this);
		
	}
	
	
	@FindBy(css="a[href=\"/horizontal_slider\"]")
	private WebElement horizonatalslider;
	
	@FindBy(css="h4[class=\"subheader\"]")
	private WebElement description;
	
	@FindBy(css="input[type=\"range\"]")
	private WebElement slider;
	
	public void openhorizontalsliderpage()
	{
		openHomePage();
		scrollToElement(horizonatalslider);
		waitforclickability(horizonatalslider);
		String expected = "Set the focus on the slider (by clicking on it) and use the arrow keys to move it right and left. Or click and drag the slider with your mouse. It will indicate the value of the slider to the right.";
		String actual = description.getText();
		
		assertEquals(expected, actual);
			
		
	}
	
	public void slider()
	{
		
		Actions action = new Actions(driver);
		int width = slider.getSize().getWidth();
		
		int pixels= width/10;
		
		//start
		action.moveToElement(slider,-width/2+8,0).clickAndHold().perform();
		
		System.out.println("Slider width: " + width);
		System.out.println("Initial value: " + slider.getAttribute("value"));
		
		//increase 0.5 every time
		for(int i=0;i<10;i++)
		{	
			action.moveByOffset(pixels, 0).perform();
			
		   //action.clickAndHold(slider).moveByOffset(pixels, 0).release().perform();
		   String value = driver.findElement(By.cssSelector("span[id=\"range\"]")).getText();
		   
		   System.out.println(value);
		   
		   
		}
		
		action.release().perform();
		
	}
	
//not working
}
