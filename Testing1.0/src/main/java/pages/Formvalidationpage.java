package pages;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibrary.Baselibrary;

public class Formvalidationpage extends Baselibrary
{
	public Formvalidationpage()
	{
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(css="a[href=\"/form_validation\"]")
	private WebElement formvalidation;
	
	@FindBy(id = "username")
    private WebElement username;
	
	//@FindBy(css="input[name=\"username\"]")
	//private WebElement username;
	

	@FindBy(id= "username-error")
	private WebElement usernameerror;
	
	
	
	@FindBy(css = "button[type=\"submit\"]")
	private WebElement submit;
	
	@FindBy(id = "email")
	private WebElement email;
	
	
	@FindBy(id= "email-error")
	private WebElement emailerror;
	
	@FindBy(id = "age")
	private WebElement age;
	
	@FindBy(id= "email-error")
	private WebElement ageerror;
	
	@FindBy(id="website")
	private WebElement website;
	
	@FindBy(id= "website-error")
	private WebElement websiteerror;
	
	@FindBy(id="password")
	private WebElement password;
	
	@FindBy(id= "password-error")
	private WebElement passworderror;
	
	@FindBy(id="terms")
	private WebElement checkbox;
	
	@FindBy(id="terms-error")
	private WebElement checkboxerror;
	
	@FindBy(id="result")
	private WebElement result;
	
	
	
	@FindBy(xpath = "//p[text()='The browser checks the fields first (required, length, pattern, email, number range). When they pass, the form is sent to the server, which can still say no: the usernames ']")
	private WebElement description;
	
	public void openformvalidation()
	{
		openHomePage();
		scrollToElement(formvalidation);
		waitforclickability(formvalidation);
		String actual = description.getText();
		String expected = "The browser checks the fields first (required, length, pattern, email, number range). When they pass, the form is sent to the server, which can still say no: the usernames ";
		//assertEquals(actual, expected);
		
	}
	
	public void username(String name)
	{
		waitforclickability(username);
		username.clear();
		username.sendKeys(name);
		
	}
	
	public void usernamevalidation()
	{
		waitforclickability(submit);
		
		//check validation broswer
		
		String browsermessage = username.getDomProperty("validationMessage");
		
		if(browsermessage !=null && !browsermessage.isEmpty())
		{
			System.out.println("username validation failed");
			System.out.println("Reason : "+browsermessage);
		}
		
		else if(usernameerror.isDisplayed() && !usernameerror.getText().isEmpty())
		{
			System.out.println("Username validation FAILED");
	        System.out.println("Reason: " + usernameerror.getText());
		}
		
		
		else
		{
			  System.out.println("No username validation error detected");
		}
		
		
	}
	
	public void email(String mail)
	{
		waitforclickability(email);
		email.clear();
		email.sendKeys(mail);
	}
	
	public void emailvalidation()
	{
		waitforclickability(submit);
		
		//check validation broswer
		
		String browsermessage = email.getDomProperty("validationMessage");
		
		if(browsermessage !=null && !browsermessage.isEmpty())
		{
			System.out.println("email validation failed");
			System.out.println("Reason : "+browsermessage);
		}
		
		else if(emailerror.isDisplayed() && !emailerror.getText().isEmpty())
		{
			System.out.println("email validation FAILED");
	        System.out.println("Reason: " + emailerror.getText());
		}
		
		
		else
		{
			  System.out.println("No email validation error detected");
		}
		
		
	}
	
	public void enterage(String number)
	{
		waitforclickability(age);
		age.clear();
		age.sendKeys(number);
	}
	
	public void agevalidation()
	{
		waitforclickability(submit);
		
		//check validation broswer
		
		String browsermessage = age.getDomProperty("validationMessage");
		
		if(browsermessage !=null && !browsermessage.isEmpty())
		{
			System.out.println("age validation failed");
			System.out.println("Reason : "+browsermessage);
		}
		
		else if(ageerror.isDisplayed() && !ageerror.getText().isEmpty())
		{
			System.out.println("age validation FAILED");
	        System.out.println("Reason: " + emailerror.getText());
		}
		
		
		else
		{
			  System.out.println("No age validation error detected");
		}
		
		
	}
	
	public void enterwebsite(String url)
	{
		waitforclickability(website);
		website.clear();
		website.sendKeys(url);
		
	}
	
	public void websitevalidation()
	{
		waitforclickability(submit);
		
		//check validation broswer
		
		String browsermessage = website.getDomProperty("validationMessage");
		
		if(browsermessage !=null && !browsermessage.isEmpty())
		{
			System.out.println("website validation failed");
			System.out.println("Reason : "+browsermessage);
		}
		
		else if(websiteerror.isDisplayed() && !websiteerror.getText().isEmpty())
		{
			System.out.println("website validation FAILED");
	        System.out.println("Reason: " + emailerror.getText());
		}
		
		
		else
		{
			  System.out.println("No website validation error detected");
		}
		
		
	}
	
	
	public void enterpassword(String pass)
	{
		
		waitforclickability(password);
		password.clear();
		password.sendKeys(pass);
		
	}
	
	
	public void passwordvalidation()
	{
		waitforclickability(submit);
		
		//check validation broswer
		
		String browsermessage = password.getDomProperty("validationMessage");
		
		if(browsermessage !=null && !browsermessage.isEmpty())
		{
			System.out.println("password validation failed");
			System.out.println("Reason : "+browsermessage);
		}
		
		else if(passworderror.isDisplayed() && !passworderror.getText().isEmpty())
		{
			System.out.println("password validation FAILED");
	        System.out.println("Reason: " + emailerror.getText());
		}
		
		
		else
		{
			  System.out.println("No password validation error detected");
		}
		
		
	}
	
	
	public void acceptcheckbox()
	{
		waitforclickability(checkbox);
		waitforclickability(submit);
		
		
		
	}
	
	
	public void checkboxerror()
	{
		waitforclickability(submit);
        String browsermessage = checkbox.getDomProperty("validationMessage");
		
		if(browsermessage !=null && !browsermessage.isEmpty())
		{
			System.out.println("terms validation failed");
			System.out.println("Reason : "+browsermessage);
		}
		
		else if(checkboxerror.isDisplayed() && !checkboxerror.getText().isEmpty())
		{
			System.out.println("terms  validation FAILED");
	        System.out.println("Reason: " + checkboxerror.getText());
		}
		
		
		else
		{
			  System.out.println("No terms validation error detected");
		}
		
		
		
		
		
	}
	
	public void result()
	{
		waitforvisibility(result);
		System.out.println("Result : "+result.getText());
	}
	
	
	public void clearwebsite()
	{
		
	}

}
