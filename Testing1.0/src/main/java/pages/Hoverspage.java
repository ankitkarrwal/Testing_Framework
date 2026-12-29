package pages;

import static org.testng.Assert.assertEquals;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibrary.Baselibrary;

public class Hoverspage extends Baselibrary
{
	public Hoverspage()
	{
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(css = "a[href=\"/hovers\"]")
	private WebElement hovers;
	
	@FindBy(xpath = "//p[text()='Hover over the image for additional information']")
	private WebElement pagedescripion;
	
	@FindBy(css="div[class=\"figcaption\"]")
	List<WebElement> profileimage;
	
	@FindBy(css="img[alt=\"User Avatar\"]")
	List<WebElement> avatar;
	
	
	public void openhoverspage()
	{
		openHomePage();
		scrollToElement(hovers);
		waitforclickability(hovers);
		
		String expecteddesc= "Hover over the image for additional information";
		String actualdesc= pagedescripion.getText();
		
		assertEquals(actualdesc, expecteddesc);
		
	}
	
	
	public void userdetails() throws InterruptedException
	{
		int i =0;
		
		for(WebElement image : avatar)
		{
			
			hovers(image);
			Thread.sleep(2000);
			
			List<WebElement> details = driver.findElements(By.cssSelector("div[class=\"figcaption\"]"));
			
			String userdetails = details.get(i).getText();
			
			System.out.println("user details are : " + userdetails);
			
			//driver.findElement(By.xpath("//a[text()='View profile']")).click();
			
			List<WebElement> profile = driver.findElements(By.xpath("//a[text()='View profile']"));
			profile.get(i).click();
			
			Thread.sleep(4000);
			
			String result = driver.findElement(By.xpath("//h1[text()='Not Found']")).getText();
			System.out.println(result);
			
			driver.navigate().back();
			i++;
			
		}
		
	}
	
	
	

}
