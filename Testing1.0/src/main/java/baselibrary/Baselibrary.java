package baselibrary;

import java.awt.Desktop.Action;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;

import applicationutilities.Applicationutilities;

public class Baselibrary implements Applicationutilities
{
	public static WebDriver driver;
	ChromeOptions options = new ChromeOptions();
	
	public void launchbrowser(String browsername)
	{
		if(browsername.equalsIgnoreCase("chrome"))
		driver = new ChromeDriver(options);
		
		
		
		else if(browsername.equalsIgnoreCase("firefox"))
			driver = new FirefoxDriver();
		
		else if(browsername.equalsIgnoreCase("edge"))
			driver = new EdgeDriver ();
		
		driver.manage().window().maximize();
		
		driver.navigate().to("https://the-internet.herokuapp.com");
		System.out.println(driver.getTitle());	
		
	}
	
	
	
	
	 public void waitforclickability(WebElement eee) 
	 {

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));       
            wait.until( ExpectedConditions.elementToBeClickable(eee)).click();    
	 }
	

     public void scrollToElement(WebElement element) 
     {

       JavascriptExecutor js =(JavascriptExecutor) driver;
       js.executeScript("arguments[0].scrollIntoView({block: 'center'});",element);   
    
    }


	
	
	public void quitbrowser()
	{
		driver.quit();
	}




	@Override
	public void waitforvisibility(WebElement eee) 
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(eee));
		
		
	}
	
	//readtextfile
	public String readtextfile(String filename) throws IOException
	{
		Path filepath= Path.of("src","test","resources",filename);
		
		String message = Files.readString(filepath,StandardCharsets.UTF_8);
		return message;
		
	}
	
	public void chromepermission()
	{
		
		
		
		    Map<String, Object> prefs = new HashMap<>();
		    prefs.put("profile.default_content_setting_values.geolocation", 1);
		    prefs.put("profile.default_content_setting_values.notifications", 2);
		    prefs.put("profile.default_content_setting_values.media_stream_camera", 1);
		    prefs.put("profile.default_content_setting_values.media_stream_mic", 1);
		    prefs.put("profile.default_content_setting_values.clipboard", 1);

		    options.setExperimentalOption("prefs", prefs);  // class-level options
		
	}




	@Override
	public void hovers(WebElement eee) 
	{
		Actions action = new Actions(driver);
		action.moveToElement(eee).perform();
		
		
	}
	
	public void openHomePage()
	{
	    driver.get("https://the-internet.herokuapp.com/");
	}

}
