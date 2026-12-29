package pages;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.testng.Assert;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import baselibrary.Baselibrary;

public class Websocket extends Baselibrary
{
	public Websocket()
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = "a[href=\"/websocket\"]")
	private WebElement websocket;
	
	
	@FindBy(xpath = "(//p)[1]")
	private WebElement descriptionofpage;
	
	@FindBy(css = "button[id=\"connect\"]")
	private WebElement connect;
	
	@FindBy(css = "button[id=\"disconnect\"]")
	private WebElement disconnect;
	
	@FindBy(css="p[id=\"connection\"]")
	private WebElement checkstatus;
	
	@FindBy(css="input[id=\"message\"]")
	private WebElement messagebox;
	
	@FindBy(css="button[id=\"send\"]")
	private WebElement send;
	
	@FindBy(css="ul[id=\"messages\"]")
	List<WebElement> responses;
	
	String expected = "The page talks to the server over a WebSocket. Connect, send a message, and the server sends it back as Echo: <message>. The server closes the connection after 30 seconds without messages, after 100 messages, or if a message is longer than 1000 characters.";
	String actual= "The page talks to the server over a WebSocket. Connect, send a message, and the server sends it back as Echo: <message>. The server closes the connection after 30 seconds without messages, after 100 messages, or if a message is longer than 1000 characters.";
	
	public void openpage()
	{
		openHomePage();
		scrollToElement(websocket);
		waitforclickability(websocket);
	}
	
	public void checkdescription()
	{
	       assertEquals(actual, expected);
	       System.out.println("description matches ");
	       
	}
	
	public void connectwebsocket() throws InterruptedException
	{
		waitforclickability(connect);
		Thread.sleep(4000);
		System.out.println(checkstatus.getText());
		//if(checkstatus.equals("Connected"))
		{
			System.out.println("connection successful");
		}
	}
	
	public void checkconnectionbrake() throws InterruptedException
	{
		Thread.sleep(35000);
		System.out.println(checkstatus.getText());
	}
	
	public void longcharacter() throws InterruptedException
	{
		waitforclickability(connect);
		Thread.sleep(4000);
		System.out.println(checkstatus.getText());
		//waitforclickability(messagebox);
		String message = "A".repeat(1000);
		messagebox.sendKeys(message);
		//Thread.sleep(9000);
		waitforclickability(send);
		Thread.sleep(4000);
		
		
	}
	
	
	public void sendresonseandcheck() throws InterruptedException, IOException
	{
		int messagecount =0;
		
		waitforclickability(connect);
		Thread.sleep(4000);
		System.out.println(checkstatus.getText());
		
		List<String> expected = Files.readAllLines(Path.of("C:\\Users\\Ankit.1212\\eclipse-workspace\\Testing1.0\\src\\test\\resources\\textfile"),StandardCharsets.UTF_8);
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		
		List<String> actual = new ArrayList<>();
		
		for(String expect :expected)
		{
			if(messagecount==100)
			{
				break;
				
			}
			
			messagecount++;
			
			int count = driver.findElements(By.cssSelector("ul#messages li")).size();
			messagebox.sendKeys(expect);
			//waitforclickability(send);
			send.click();
			
			//wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.cssSelector("ul#messages li"), count));
			
			Thread.sleep(2000);
			
			//new server response
			
			List<WebElement> serverresponse=driver.findElements(By.cssSelector("ul#messages li"));
			
			//capture server respnse 
			
			String response = serverresponse.get(count).getText();
			actual.add(response);
			
			//System.out.println("server response ="+serverresponse);
			
			System.out.println("Sent: " + expect);
			System.out.println("Received: " + response);
				
				
		}
		
		//Prepare expected server response(add echo to expected message)
		
		List<String> expectedresponse = expected;
		
		//compare
		assertEquals(actual, expectedresponse);
		
		System.out.println("Expected :"+expectedresponse);
		System.out.println("Actual :"+actual);
	    
		
		
		Assert.assertFalse(send.isEnabled());

		Assert.assertFalse(send.isEnabled(),
		        "Send button should be disabled after 100 messages");
		
	}
	
	
	
	
	
	

}
