package pages;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibrary.Baselibrary;

public class Canvaspage extends Baselibrary
{
	public Canvaspage()
	{
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(css="a[href=\"/canvas\"]")
	private WebElement canvas;
	
	@FindBy(id="canvas")
	private WebElement canvasbox;
	
	@FindBy(id="canvas-log")
	private WebElement canvaslog;
	
	public void opencanvaspage()
	{
		scrollToElement(canvas);
		waitforclickability(canvas);
		
	}
	
	
	public void drawoncanvas() throws InterruptedException
	{
		Actions act = new Actions(driver);
		
		int[][] points = { {10,20},{20,30},{30,40}};
		
		for(int[]point : points)
		{
			act.moveToElement(canvasbox,point[0] , point[1]).click().perform();
			Thread.sleep(3000);
			System.out.println(canvaslog.getText());
			
		}
		
		
		canvasbox.sendKeys("Ankit Verma ");
		act.sendKeys(Keys.ENTER);
	
		Thread.sleep(3000);
		System.out.println(canvaslog.getText());
		
		//draw random dots  
		
		act.moveToElement(canvasbox,50,50).perform();
		System.out.println(canvaslog.getText());
		
		act.moveToElement(canvasbox,100,100).perform();
		System.out.println(canvaslog.getText());
		
		act.moveToElement(canvasbox, 150, 150).perform();
		System.out.println(canvaslog.getText());
		
		act.moveToElement(canvasbox, 200, 300).perform();
		System.out.println(canvaslog.getText());
		
		canvasbox.sendKeys("Ankit Verma ");
		act.sendKeys(Keys.ENTER).perform();;
		
		Thread.sleep(3000);
		System.out.println(canvaslog.getText());
		
		
	}

}
