package test;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.Baselibrary;
import basetest.Basetest;
import pages.Formvalidationpage;

public class Formvalidationtest extends Basetest
{
	Formvalidationpage obj;
	
	@BeforeTest
	public void launchurl()
	{
		//launchbrowser("chrome");
		obj= new Formvalidationpage();
	}
	
	
	@Test(priority = 1,enabled = true)
	public void openvalidationpage()
	{
		obj.openformvalidation();
	}
	
	@Test(priority = 2,enabled = true)
	public void enterusername()
	{
		obj.username("ankit");
		obj.usernamevalidation();
		
		obj.username("ank");
		obj.usernamevalidation();
		
		obj.username("a");
		obj.usernamevalidation();
		
		obj.username(" ");
		obj.usernamevalidation();
		
		obj.username("ANKIT");
		obj.usernamevalidation();
		
		obj.username("@#$%");
		obj.usernamevalidation();
		
		obj.username("aaaaaaaaaaaaaaaaaaaaa");
		obj.usernamevalidation();
		
		obj.username("aaaaaaaaaaaaaaaaaaaa");
		obj.usernamevalidation();
		
		obj.username("aaaaaaaaaaaaaaaaaaa");
		obj.usernamevalidation();
		
		obj.username("aaaa");
		obj.usernamevalidation();
		
		obj.username("Ankit Verma");
		obj.usernamevalidation();
		
		obj.username("Ankit_Verma");
		obj.usernamevalidation();
	}
	
	@Test(priority = 3, enabled= true)
	public void enteremail()
	{
		obj.email("abc@test.com");
		obj.emailvalidation();
		
		obj.email("abc");
		obj.emailvalidation();
		
		obj.email("#t@test.com");
		obj.emailvalidation();
		
		obj.email("@test.com");
		obj.emailvalidation();
		
		obj.email("abc@test");
		obj.emailvalidation();
		
		obj.email("abc@test.com.com");
		obj.emailvalidation();
		
		
		obj.email("abc@test.in");
		obj.emailvalidation();
		
		obj.email("abc123@test");
		obj.emailvalidation();
		
		obj.email("abc.123@test");
		obj.emailvalidation();
		
		obj.email("abc_123@test.com");
		obj.emailvalidation();
		
		obj.email("abc12@3@test.com");
		obj.emailvalidation();
		
		obj.email("abc#123@test.com");
		obj.emailvalidation();
		
		obj.email("abc123@@test.com");
		obj.emailvalidation();
		
		obj.email(" ");
		obj.emailvalidation();
		
	}
	
	@Test(priority = 4,enabled=true)
	public void checkage()
	{
		
		System.out.println("Age Restrication started");
		
		obj.enterage("0");
		obj.agevalidation();
		
		obj.enterage("abc@#$");
		obj.agevalidation();
		
		obj.enterage("1");
		obj.agevalidation();
		
		obj.enterage("121");
		obj.agevalidation();
		
		obj.enterage("120");
		obj.agevalidation();
		
		obj.enterage("119");
		obj.agevalidation();
		
		obj.enterage("-120");
		obj.agevalidation();
		
		obj.enterage("2");
		obj.agevalidation();
		
		obj.enterage("5.5");
		obj.agevalidation();
		
		obj.enterage("10");
		obj.agevalidation();
		
		obj.enterage("20");
		obj.agevalidation();
		
		obj.enterage("99");
		obj.agevalidation();
		
		obj.enterage("100");
		obj.agevalidation();
		
		obj.enterage(" ");
		obj.agevalidation();
		
		obj.enterage("101");
		obj.agevalidation();
		
		obj.enterage("50");
		obj.agevalidation();
		
		obj.enterage("1_0");
		obj.agevalidation();
		
		obj.enterage("0.11");
		obj.agevalidation();
		
		
		
	}
	
	@Test(priority = 5,enabled=true)
	public void checkwebsite()
	{
		
		System.out.println("Website validation started");
		
		
		obj.enterwebsite("https://abc.com");
		obj.websitevalidation();
		
		obj.enterwebsite("https://abc.com.com");
		obj.websitevalidation();
		
		obj.enterwebsite("ttabc.com");
		obj.websitevalidation();
		
		obj.enterwebsite("12344");
		obj.websitevalidation();
		
		obj.enterwebsite("https");
		obj.websitevalidation();
		
		obj.enterwebsite(".com");
		obj.websitevalidation();
		
		obj.enterwebsite("ABC");
		obj.websitevalidation();
		
		obj.enterwebsite("@#$");
		obj.websitevalidation();
		
		obj.enterwebsite("");
		obj.websitevalidation();
		
		obj.enterwebsite("😁");
		obj.websitevalidation();
		
		
		obj.enterwebsite("<abc>/?");
		obj.websitevalidation();
		
		
	}

	@Test(priority = 6,enabled= true)
	public void checkpassword()
	{
		System.out.println("check password error");
		
		obj.enterpassword("abc");
		obj.passwordvalidation();
		
		obj.enterpassword("");
		obj.passwordvalidation();
		
		obj.enterpassword("a");
		obj.passwordvalidation();
		
		obj.enterpassword("                 ");
		obj.passwordvalidation();
		
		obj.enterpassword("________________");
		obj.passwordvalidation();
		
		
		obj.enterpassword("abcdefgh");
		obj.passwordvalidation();
		
		obj.enterpassword("abc1234");
		obj.passwordvalidation();
		
		obj.enterpassword("abc!@#$%^&*");
		obj.passwordvalidation();
		
		obj.enterpassword("abc".repeat(20));
		obj.passwordvalidation();
		
		obj.enterpassword("abc abc abc");
		obj.passwordvalidation();
		
		obj.enterpassword(" abc12345 ");
		obj.passwordvalidation();
		
		obj.enterpassword("123abc0987");
		obj.passwordvalidation();
		
		obj.enterpassword("abc456789");
		obj.passwordvalidation();
		
		obj.enterpassword("00000000");
		obj.passwordvalidation();
		
		
		
	}
	
	@Test(priority = 7,enabled=true)
	public void rejectterms()
	{
		System.out.println("Reject terms and condition");
	     obj.checkboxerror();
		
	}
	
	
	@Test(priority = 8,enabled=true)
	public void createsuccessaccount() throws InterruptedException
	{
		obj.username("ankit");
		obj.usernamevalidation();
		obj.email("Ankit@test.com");
		obj.emailvalidation();
		obj.enterage("22");
		obj.agevalidation();
		obj.enterwebsite("");
		obj.enterpassword("Ankit@12345");
		obj.passwordvalidation();
		obj.acceptcheckbox();
		obj.checkboxerror();
		Thread.sleep(3000);
		obj.result();
	}
	
}
